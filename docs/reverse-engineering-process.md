# Reverse-Engineering Process

How the sources in this repo were produced.

## 1. Artifact acquisition

- The head unit is reachable via `adb` at `localhost:5555` (rooted, chroot).
- **Authoritative artifact** — pulled from the running install:
  ```
  adb -s localhost:5555 shell pm path com.syu.ms
  adb -s localhost:5555 pull /data/app/com.syu.ms-j6icD5IhoaMBSmOs9tJSBQ==/base.apk \
      artifacts/com.syu.ms.device.base.apk
  ```
  `sha256 = 3287964d540b98f8c84cb95f08fa01d1e270ab826efc9f9a430eb98766aa896d`
  `version 26.1015 (2126101519)`, minSdk/targetSdk 24.
- **Provided build** — `com.syu.ms.apk` (repo root):
  `sha256 = ab96d9914a94dc5d6ef01be70a1779b16408aef2a92bf8294c998410d90d8533`,
  `version 26.0824 (2126082415)`. Older; kept for comparison.

> The two differ (dex size +40 KB in the device build, native `lib/` present
> only on device). The device build is the analysis target.

## 2. Static decompilation

- **jadx 1.5.6** (jadx CLI, `--no-res`) → `app/src/main/java/` (3700 Java files,
  0 errors). Run via the JAR directly (Debian `jadx` wrapper has a cwd bug):
  ```
  java -cp /usr/share/jadx/lib/jadx-1.5.6-all.jar jadx.cli.JadxCLI \
      --no-res -d app/src/main/java <apk>
  ```
- **apktool 2.7.0** → smali, decoded `res/`, `assets/`, binary → text
  `AndroidManifest.xml`.
- **REA MCP tools** — `decode_android_resources` (apktool backend) for a quick
  metadata manifest check. Full REA Android decompilation needs
  `REA_JADX_MCP_JAR` → `/opt/rea/jadx-headless-mcp-0.7.1-all.jar` (configured in
  `/root/.pi/agent/mcp.json`; takes effect on next agent/MCP restart).

## 3. Package inventory

jadx decompiled **both** `classes.dex` (app logic + framework copy) and
`classes2.dex` (largely more obfuscated core logic). Top-level packages:

| Package | Files | Role |
|---|---|---|
| `android.*` | ~2016 | Private bundled copy of the Android framework the system app links against |
| `k0`, `n0`, `o1`, `a`...`z` (`X0`/`X1` variants) | ~1277 | ProGuard-obfuscated core: CAN protocol, serial, UI state machines, audio mgmt |
| `com.*` | ~184 | `com.syu.jni` (JNI stubs), `com.syu.ms` (R), `com.android.fmradio`, `com.google.gson`, `com.android.server/internal` (bundled) |
| `module.*` | 64 | `bt`, `canbus`, `sound`, `tv`, `video` |
| `ui`, `util`, `plugins`, `share`, `base`, `chip`, `app` | ~120 | UI framework, logging, plugins (BusKtv/DabDev/EasyConn/Wenet/ZLink), content provider, base config, chip HAL, entry points |

## 4. Native side

The APK ships only **`libsyu_uinput.so`** (arm64/armv7/x86/x86_64), a small
uinput (virtual input device) helper:
`Java_com_syu_jni_SyuUInput_{openDev,keyEvent,move}` → `/dev/uinput`.
All other JNI (`ControlNative`, `SyuJniNative`, `SerialNative`, `ToolsJni`,
`TouchNative`, `JniI2c`, ...) resolves to **framework/native libraries outside
this APK** (e.g. `libsyu_*.so` in `/system/lib64`).

## 5. Cross-checking / runtime

- `adb logcat` filtering for the app's tag names (e.g. `Boot`, `MCU`) to observe
  live behavior.
- REA ADB tools (`inspect_adb_device`, `read_adb_logcat`, `list_adb_processes`)
  for runtime evidence when a static claim needs runtime confirmation.

## Obfuscation notes

- Class/member names are ProGuard-mangled (`a`, `b`, `f223b`, `K2()`). jadx emits
  comments like `renamed from: b, reason: collision with root package name`.
- To recover intent: follow call graphs (which REA `trace_android_references`
  provides on restart), string pools, resource IDs, and JNI `System.loadLibrary`
  / `native` method names which retain real names.
- `R.java` / resource names and the **unobfuscated** classes (`app.*`, `base.*`,
  `chip.*`, `module.*`, `com.syu.jni.*`, `ui.Bar`, `util.log.*`) are the anchor
  points for mapping.
