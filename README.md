# com.syu.ms — SYU Head-Unit Master Service (reverse-engineered)

This repo is a **reverse-engineering reconstruction** of `com.syu.ms`, the
integral master service app on the SYU head unit. It runs with
`android:sharedUserId="android.uid.system"` (system privilege).

## Build status

This project is **analysis scaffolding**, not a drop-in build. See
[`docs/rebuild.md`](docs/rebuild.md) for the actual APK rebuild path and
[`docs/reverse-engineering-process.md`](docs/reverse-engineering-process.md)
for how the sources were produced.

## Contents

- `app/src/main/java/` — Decompiled Java (jadx 1.5.6) of the device build (26.1015)
- `app/src/main/smali/` — Smali (apktool 2.7.0) of the device build
- `app/src/main/res/`, `app/src/main/assets/` — Decoded resources/assets
- `docs/` — Documentation & findings
- `tools/` — Helper scripts
- `artifacts/` — Pulled APKs (git-ignored)
- `analysis/`, `notes/` — Ledger and working notes

## Highlights

- **`app.App`** — Application class: boot sequencing, MCU detection, wake lock,
  UART/serial bring-up, volume-bar UI.
- **`app.ModuleService`** — dispatches module intents (radio, bt, dvd, sound,
  ipod, tv, canbus, tpms, dvr, steer, obd, test, can.up, amp, ...).
- **`com.syu.jni.*`** — JNI binding stubs.
- **`module.*`**, **`base.*`**, **`chip.Chip`** — feature modules & HAL glue.
- **`o1`, `n0`, `k0`, `a`, `u0`, `y0`, ...** — ProGuard-obfuscated core logic.

See [`docs/architecture.md`](docs/architecture.md) and the findings ledger in
[`docs/bugs.md`](docs/bugs.md).

---
*Reverse-engineering analysis scaffold. Not affiliated with SYU. For research /
service-repair use.*