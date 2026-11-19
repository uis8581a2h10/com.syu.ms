# com.syu.ms — Package/Class Deobfuscation Map

The app is ProGuard-obfuscated. Unobfuscated (real-name) anchor classes:
`app.*`, `base.*`, `chip.*`, `module.*`, `com.syu.jni.*`, `ui.*`, `util.*`,
`plugins.*`, `share.*`, `com.android.fmradio.*`. Everything under single-letter
and letter+digit packages is mangled.

`tools/deobfuscate.sh` applies renames from `analysis/mapping.txt`. Keep this
file as the human-readable ledger.

## Confirmed / highly-inferred roles

| Obfuscated | Role | Evidence |
|---|---|---|
| `app.App` | `Application` subclass | `onCreate` boot sequence, wake lock, serial bring-up |
| `app.ModuleService` | Master module dispatcher | maps `com.syu.ms.*` intents → `g.K2().p2(id)` |
| `app.Receiver` | Boot/media/a2dp/screen broadcast receiver | `BOOT_COMPLETED`, `MEDIA_*`, a2dp acquire/release, navi |
| `app.ReceiverApp` | Package added/removed receiver | manifest `PACKAGE_ADDED/REMOVED` |
| `a.b` | `DataMain` — module package-name table | string constants `com.syu.gallery/media/bt/dvd/radio/...` |
| `u0.b` | `DataMisc` — global state store | huge static field table (`A..Z`, `A0..`, booleans/ints/strings) |
| `base.Configure` | Configuration | `Key` enum (dvd/radio/bt/audio/... modules), `Property` enum (persist.* / sys.* props) |
| `base.a` | Audio device interface | `AudioManager` volume helpers |
| `a1.a` | Steering-wheel control | Log tag `Steer`, `steerEvent`, `onLongClick`, `func` mapping |
| `g1.e`, `a.e` | Boot/IC state | `App` uses `g.e.a()`, `a.e.c(...)` for IC error / mode |
| `com.syu.jni.*` | JNI bindings | `ControlNative`, `ToolsJni` (cmd_*), `SerialNative`, `TouchNative`, `SyuUInput` |
| `module.sound.*` | DSP sound chips | `C7738`, `DU561`, `C7729`, `C3702`, `AudioDevice` (per-chip audio control) |
| `module.canbus.*` | CAN bus protocol | `a..z` classes, `HJ_AutoTestService` |
| `module.bt.*` | Bluetooth radio | `CmdBtSG9832`, `CmdBtSofia` |
| `com.android.fmradio.*` | FM radio | `FmService`, `FmNative`, `RdsTextChars` |

## Anchor points for mapping (unobfuscated)

- `ui.Bar`, `ui.a` … — on-screen volume/system bar
- `base.event.*` — event bus
- `util.log.LogRecorder` — logging to sdcard when `/sdcard/record_debug` exists
- `share.ShareProvider` — exported content provider
- `plugins.*` — BusKtv, DabDev, EasyConn, Wenet, ZLink (device-link integrations)

## Workflow

1. Add a confirmed role to `analysis/mapping.txt`.
2. Run `tools/deobfuscate.sh` to produce `analysis/deobf/` with renames applied.
3. Verify references still resolve (rename is applied globally).
4. Record confidence in this file. Use REA `trace_android_references` (after
   MCP restart with JADX jar) for call-graph evidence to raise confidence.