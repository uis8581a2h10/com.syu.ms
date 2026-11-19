#!/usr/bin/env bash
# deobfuscate.sh
#
# Generate an ALIAS MAP that makes the ProGuard-mangled, single-letter
# packages/classes readable, and produce a deobfuscated copy of the Java
# tree in which each class file is renamed (in place, same package) and every
# reference rewritten, so the output stays a linked renaming.
#
# Mapping file format (analysis/mapping.txt), edit as you identify roles:
#
#     a/b    DataMain       -> class b in package a becomes a.DataMain
#     u0/b   DataMisc
#
# If the new name contains '/', it is taken as the full target FQN (allows
# moving packages). Otherwise the new name replaces just the class simple name
# and the class stays in its original package.

set -euo pipefail

SRC="${1:-app/src/main/java}"
MAP="${2:-analysis/mapping.txt}"
OUT="${3:-analysis/deobf}"

if [[ ! -d "$SRC" ]]; then
  echo "source dir not found: $SRC" >&2
  exit 1
fi

mkdir -p "$(dirname "$MAP")"

if [[ ! -f "$MAP" ]]; then
  cat > "$MAP" <<'EOF'
# com.syu.ms deobfuscation map
# format: fqn  readname  (one per line)
# fqn uses '/' for dots, e.g. a/b  DataMain
EOF
fi

rm -rf "$OUT"
mkdir -p "$OUT"
cp -r "$SRC"/. "$OUT"/

# Read the map once into arrays.
map_old=()
map_new=()
while read -r old new; do
  [[ -z "$old" || "$old" == '#'* ]] && continue
  map_old+=("$old")
  map_new+=("$new")
done < "$MAP"

for i in "${!map_old[@]}"; do
  old="${map_old[$i]}"
  new="${map_new[$i]}"

  pkg="$(dirname "$old")"          # e.g. a
  oldcls="$(basename "$old")"      # e.g. b
  if [[ "$new" == */* ]]; then
    newfqn="$new"                  # explicit target FQN (may move package)
  else
    newfqn="$pkg/$new"             # same package, new class name
  fi
  olddot="${old/\//.}"
  newdot="${newfqn/\//.}"

  # 1) rename the class file in place
  oldpath="$OUT/$old.java"
  if [[ -f "$oldpath" ]]; then
    newpath="$OUT/$newfqn.java"
    mkdir -p "$(dirname "$newpath")"
    mv "$oldpath" "$newpath"
    # fix the 'package ...' declaration at top of the moved file
    newpkg="$(dirname "$newfqn")"
    sed -E -i "s|^package[[:space:]]+.*;|package ${newpkg};|" "$newpath"
  fi

  # 2) rewrite references to the dotted name anywhere (word-boundary guarded)
  while IFS= read -r f; do
    sed -E -i "s|\\b${olddot}\\b|${newdot}|g" "$f"
  done < <(grep -rl -- "${olddot}" "$OUT" 2>/dev/null || true)
done

echo "Deobfuscated tree written to: $OUT"
echo "Edit $MAP to add roles, then re-run."