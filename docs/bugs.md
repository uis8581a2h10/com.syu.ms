# Bugs Ledger

Reverse-engineered findings about possible defects in `com.syu.ms` (device
build 26.1015). This is a living document; add entries as bugs are confirmed.
Each entry should note: symptom, affected code, static evidence, and (if known)
runtime/logcat evidence.

## Open / under investigation

### 1. `Thread.sleep` in DSP sound module code paths
- **Files:** `module/sound/C32107.java`, `C2313.java`, `C7729.java`, `C3702.java`,
  `C7604.java`, `DU561.java`, `DU561NEW.java`, `DU561NEW2.java`,
  `C7738NOR_QC.java`, `C7738NOR_QUALCOMM.java` (blocks of 50-600 ms).
- **Concern:** Long `Thread.sleep` inside DSP init/control paths can stall the
  caller. If these run on a UI/main handler, they cause jank/ANRs. Needs runtime
  confirmation of the calling thread.

### 2. Empty `catch (Exception ...) { }` swallows
- **Scope:** ~59 empty catch blocks in the app's own code (excludes the bundled
  framework). Silent failures are hard to diagnose.

### 3. Array indexing from JNI reads without bounds checks
- **Pattern:** Many callers of `ToolsJni.cmd_*_read_*` index result arrays
  `[0]`/`[1]` without length guards. If the native layer returns short/empty
  data, this raises `ArrayIndexOutOfBoundsException`.
- **Counter-example:** `App`'s `Mcu-` thread already guards with `length >= 2` —
  but other call sites may not.

## Notes for runtime confirmation

- Use `adb -s localhost:5555 logcat` filtering the app's log tags:
  `Boot`, `MCU`, `C7729`, `Steer`, `chip`, `VOL`, `DBG`, `main`, `Mouse`, `Home`.
- REA ADB tools (`read_adb_logcat`, `list_adb_processes`) can capture live
  evidence once the MCP session picks up the configured JADX jar.

## Placeholder (to be filled from user reports)

- The user reports the app has bugs to fix on the head unit. The specific
  observable symptoms should be documented here as they are provided or
  reproduced. Likely candidates from the code: audio/DSP init hangs, CAN
  protocol glitches, boot screen stuck, volume-bar issues, steering response,
  or resource leaks.