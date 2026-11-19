# Architecture

`com.syu.ms` is the SYU head-unit **master service** (run as `android.uid.system`).
It is a monolithic system app: it bundles a private copy of part of the Android
framework (`android.*`), third-party libs (`com.google.gson`, `javax.microedition`),
and the app's own logic. The app's own logic is split across:

- **Entry points** (`app.*`, `base.*`, `chip.*`, `module.*`, `com.android.fmradio.*`)
- **Obfuscated core** (single-letter / letter+digit packages)

## Boot sequence (`app.App.onCreate`)

1. Start `Mcu-` thread → `ToolsJni.cmd_148_read_data(2,170)` to detect MCU
   (checks bytes `0x55 0xAA`).
2. `m1.c.m()`, `q0.y(1)`, `a.a.b(this)` (install uncaught-exception handler).
3. Register receivers, init config, acquire WAKE_LOCK.
4. Serial/UART bring-up via `App.l()` (baud depends on `ro.fyt.mcu_type`).
5. Volume bar UI (`App.f()`), boot-anim wait loop (`App.a` runnable), screen-on
   tracking (`u0.d.k3`).

## Module dispatch

`app.ModuleService.onBind` maps `com.syu.ms.*` intent actions to module IDs and
delegates to `g.K2().p2(id)`. Module IDs:

```
main 0, radio 1, bt 2, dvd 3, sound 4, ipod 5, tv 6, canbus 7, tpms 8,
dvr 9, steer 10, customer 11, obd 12, test 13, can.up 14, amp 15,
emitter 16, gsensor 17, gestrue 18
```

## Configuration (`base.Configure`)

- `Key` enum: which modules are present (`dvd_module`, `radio_module`, ...).
- `Property` enum: tunable properties, mostly `persist.lsec.*` / `sys.lsec.*` /
  `persist.fyt.*` / `ro.fyt.*` system properties (audio focus, TPMS serial,
  backlight linkage, power key, panel light, block google map, stream limits...).

## JNI (`com.syu.jni.*`)

| Class | Purpose |
|---|---|
| `ToolsJni` | `cmd_*` commands to the MCU / BSP (read data, set video mode, led colors, gsensor, backcar, fan...) |
| `ControlNative` | core native control |
| `SyuJniNative` | system integration |
| `SerialNative` / `JniSerial` | serial port access |
| `TouchNative` / `SyuUInput` | touch & virtual uinput (`libsyu_uinput.so`) |
| `JniI2c` / `I2c6225VideoJni` | I2C + video |
| `JniSpectrum`, `JniToolkit`, `LsecIfly`, `ToolsJni` | spectrum, toolkit, iFlytek voice |

Only `libsyu_uinput.so` is bundled; other natives live in the framework.

## Feature modules (`module.*`)

- `module/sound/*` — DSP amp chips: `C7738*`, `C7729`, `DU561*`, `C3702`,
  `C7604`, `C32107`, `AudioDevice`. Per-chip register sequences, volume, EQ.
- `module/canbus/*` — CAN protocol state machines for the car (many models `a..z`),
  plus `HJ_AutoTestService`.
- `module/bt/*` — Bluetooth radio chips (`CmdBtSG9832`, `CmdBtSofia`).
- `module/tv`, `module/video` — TV / video input.

## Key obfuscated classes

| Class | Role (inferred) |
|---|---|
| `a.b` → `DataMain` | module package-name table (`com.syu.gallery`, `com.syu.radio`, ...) |
| `u0.b` → `DataMisc` | huge global mutable state store |
| `a1.a` → `SteerControl` | steering-wheel key handling |
| `o1.*` → framework utils | handlers, maps, tasks, executor, event bus |

See `docs/deobfuscation.md` for the full ledger.