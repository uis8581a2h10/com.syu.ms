# com.syu.ms — Audio Control Analysis

Focus: **how audio focus / priority works** and **how to drive it from a test app**,
plus the per-channel volume/EQ control surface.

Evidence paths:
- `analysis/deobf/` — deobfuscated decompiled master service (source of truth here)
- `jadx_out/src/sources/` — raw jadx output of `com.syu.ms`
- `/root/bt/jadxout/sources/` — decompiled BT app (`com.syu.bt`)
- Live device (u8581, platform 825, chip **C2313**) via `adb -s localhost:5555`

---

## 1. The focus model: "appId", not Android AudioFocus

The master service routes/ducks audio with a **single "current app channel" state
(appId, 0–19)**. Everything — MCU/BSP channel routing, amp muting, DSP state — is
keyed off it. Android audio focus is *also* used, but the actual audibility of
phone music is decided by this appId state machine.

### 1.1 The focus API

`u0.DataMisc.f17306c` is the current focus object (an implementation of `u0.h`).
Setting it is one call:

```java
u0.DataMisc.f17306c.c(appId);   // u0/a.java  →  "========>>>> to Appid : " + appId
```

`u0.a.c(int)` (u0/a.java:154) is the real handler. Key logic (verbatim):

```java
Log.e("Qin", "========>>>> to Appid : " + i2);
Log.e("Qin", "========>>>> Appid DataBt.sPhoneWork: " + h0.c.G
        + " DataBt.weCatState: " + h0.c.f2509m0
        + " DataBt.phoneVoice: " + h0.c.U);
boolean z4 = h0.c.G == 1 || h0.c.f2509m0 || h0.c.U == 1;   // BT call / wechat / phone voice
if (z4) i2 = 2;                    // BT phone ALWAYS wins → force appId 2
else if (i.l3().f17479x) i2 = 15;  // some in-call state → appId 15
u0.DataMisc.F = i2;
...
if (i2 >= 0 && i2 < 20) {
    d.s(i2);
    Log.e("Qin", "-------------UI Change AppId to " + i2);
    g(i2);                          // → write MCU state (below)
    y0.f.f18029b.a(i2);             // notify AudioDevice
    ...
} else  log "切换通道条件不满足，返回！！！"  // switch blocked when MCU/ACC off
```

**Gating:** the switch is refused unless MCU power (`sMcuOn`) and ACC
(`sAccOn`) are on. While a BT call / WeChat / phone-voice session is active,
appId is forced to 2 (BT phone) — this is the top priority.

### 1.2 appId → MCU state table

`u0/a.java` static table `f17288h` (initialized `h()` at u0/a.java:144):

```java
f17288h = {27,18,23,25,16,21,17,24,26,40,41,35,36,37,39,42,43,44,...}
// index:  0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17
```

`g(i2)` sends the mapped byte over serial to the MCU, which does the actual
routing/muting on the audio path:

```java
public final void g(int i2) {
    int i3 = f17288h[i2];
    k.s(1, 0, i3);          // MCU frame: cmd=1, sub=0, state=i3
    ...
}
```

Observed in logcat while BT music tab is active:
`E sound: audioType = 3 current: 36 to :36 max: 36` — the per-1-second sync loop
confirming appId **3** is the live focus.

### 1.3 Known appId values (from call sites)

| appId | Meaning | Evidence |
|---|---|---|
| 0 | null / launcher (release) | `Ipc_New.requestAppId(0)`, `Receiver: com.zjinnova.zlink → c(0)` |
| 1 | radio | `e/h.java:167` (RADIOTAENTER) |
| 2 | **BT phone (HFP)** | `u0/a.c()` forces `i2=2` on call; BT app `isAppIdBtPhone(): DATA[0]==2` |
| 3 | **BT music (A2DP)** | BT app `isAppIdBtAv(): Main.DATA[0]==3`; music tab requests it |
| 5 | carplay? | `e1/j.java:39` |
| 10 | Carlink / phone mirror | `Receiver.Y()`, `EasyConn.g0()`, `g1/c.java` — "com.tima.carnet.vt" |
| 14 | ? | `e1/j.java:41`, `g/a.java:143` (pair 5/14) |
| 15 | BT phone (TZY/customer variant) | `isAppIdBtPhone(): DATA[0]==15` |
| 16 | OBD | `Receiver.b0()`: `status!=0 → c(16)`, `else c(-1)` |

`u0.DataMisc.D` = current appId (readable via binder get, §3.2). `-1` = "restore
previous" (`DataMisc.C` holds previous value).

### 1.4 Why you only hear the phone in the BT app's music tab

Two independent things must be true for A2DP audio to come out of the speakers:

1. **Android audio focus** — `com/syu/bt/page/Page_Av.java:124` (music tab
   `resume()`):
   ```java
   MyMediaPlayer.getIntances().audioManager.requestAudioFocus(
       MyMediaPlayer.afChangeListener, 3 /*STREAM_MUSIC*/, 1 /*DURABLE*/);
   ```
2. **appId 3 over IPC** — same `resume()`:
   ```java
   if (CustomerUtil.isYFConfig() || !Bt_IpcObj.isAppIdBtAv())
       App_Bt.getInstance().mIpcObj.requestAppIdRight(FinalBtCtrl.Page_Av);
   ```
   which chains:
   ```
   requestAppIdRight(Page_Av=10010)                 com/syu/app/ipc/Bt_IpcObj.java:686
     → Ipc_New.requestAppIdBtAv()                   Ipc_New.java:1644
     → Main.requestAppIdByOnTop(3)                  Main.java:207
     → Main.requestAppId(3) → PROXY.cmd(0, 3)       Main.java:202
     → IRemoteModule.cmd(0, [3], null, null)        binder transact 1
     → master: u0/i.N2 case 0                       u0/i.java:530
     → u0.DataMisc.f17306c.c(3)                     → MCU state 23, speakers unmute A2DP
   ```
   The BT app **re-asserts every 1 s** (`Runnable_REQEUST`, Main.java:221) until
   the readback (`Main.getI(0)`) returns 3, so the music tab is sticky. Leaving
   the tab sends `requestAppId(0)` ("null") and the MCU mutes the A2DP path —
   even though the A2DP link and Android focus survive. **That is the bug you
   see: focus alone is not enough; appId must be 3.**

Other A2DP focus sources the master service accepts (same `X()`/`Y()` pair,
`app/Receiver.java:108-131`):

| broadcast action | effect |
|---|---|
| `net.easyconn.a2dp.acquire` / `com.eryanet.a2dp.acquire` / `com.carnet.vt.a2dp.start` | `c0.a.sEasyconnA2dpRequire = true` → focus → appId 3 (1 s delay), `X()` |
| `net.easyconn.a2dp.release` / `com.eryanet.a2dp.release` / `com.carnet.vt.a2dp.stop` | release → restore prev appId, `Y()` |
| `BluetoothA2dp.ACTION_CONNECTION_STATE_CHANGED` (state 2) | only if `Configure.Property.BLUETOOTH_TYPE.d(-1) > 0` → `y0.h.M()` (A2DP state init) |
| `com.zjinnova.zlink` | if appId ∈ {3,10} → `c(0)` (release) |

Gate for the broadcast path: `f.b.f1877d.f1880c.h()` — true only when the
"audio from play status" strategy is active (`f/d.java:273` `h(){return true;}`
vs `f/a.java` `h(){...}`), selected by `g.f.f(13)` (feature level ≥ 13).

---

## 2. Volume & channel controls (DSP / amp layer)

### 2.1 Hardware path

```
binder IRemoteModule.cmd(id, ints,...)  (module 4 = sound, handled by y0.j.N2)
  → y0.h.s0(cmdId, args...)  (y0/h.java:1212)
  → j.a3().L2().s(cmdId, ...)  → serial frame to MCU/BSP (z.k.s, "AT#" prefix
     frames, /dev/ttyS3 or /dev/ttyMbx3, 115200 baud)
  → MCU/BSP writes the audio IC (this device: C2313, 4-channel DSP amp)
```

Logcat confirms the link: `E BT: BT write data: AT#…`, `E MCU: Send to Mcu Data:`.

### 2.2 Sound-module command IDs (`y0/j.N2`, module/sound binder)

| cmd | args | effect (AudioDevice method) |
|---|---|---|
| 0 | [v] | main volume step (`h.u0`): +/− step, `k.s(231, vol)` to MCU |
| 1 | [a,b] | `h.p(a,b)` |
| 3 | [a,b] | `h.k(a,b)` |
| 6 | [idx, val] | `h.g0` (legacy index/value) |
| **12** | [src 0–47, vol 0–20] | **`y0.h.g0(src,vol)` — per-source main volume** (VERIFIED LIVE): persists, MCU id 82+src, and logs `D sound: vol = N volBt = 36;volPlayer = 0;volNavi = 36;volVa = 7;volFm = 0;volNotify = 5 appid : 15` |
| **9** | [ch, gain] | **`AudioDevice.M(ch,gain)` — per-channel gain write**, `y0.h.s0(9, ch, x0(ch)+gain)`; log `C2313: index== ch, gain: v` |
| **15** | [ch, val] | `AudioDevice.L(ch,val)` |
| **18** | [ch, val] | `y0.h.s0(18, ch, val)` — per-channel volume (from `AudioDevice` `L()`/internal) |
| **20** | [ch, val] | `AudioDevice.O(ch,val)` — `y0.h.s0(20, ch, y0(ch)+val)` — per-channel volume (alt scale) |
| **27** | [a,b] / [on] | speaker gain (`y0.h.s0(27, …)`) |
| 28 | [on] | `AudioDevice.E0` — **bass boost on/off** (`STORE.P2BASSON`) |
| 29 | [0x20000\|0x40000, v] | `AudioDevice.D0` — P2B filter gain (L/R) |
| 30 | [0x20000\|0x40000, v] | `AudioDevice.C0` — P2B filter freq (L/R) |
| 31 | [65552/65568/…, v] | speaker phase/link (4 variants) |
| 36 | [a,b,c] | `AudioDevice.B0` |
| 37 | [v] | `y0.h.s0(37, v)` |
| 51–55 | … | mode/loud/surround group: `s0(51,0,100)`, `s0(52, this.I)`, `s0(55, on)` |
| 64 | [on] | `y0.h.s0(64, on)` |
| 67/73 | — | special passthrough (skips normal path) |
| 72 | [on] | **`s0(72,1/0)` — "customize/lock" master flag** (set whenever any custom
  EQ/channel value is written; cleared by `AudioDevice.C()`) |
| 79/80 | [on] | `k.s(1,0,215/216)` / `(1,0,217/218)` — direct MCU pairs |
| 86 | [v] | delayed via `o1.j.c(new b(ints,86))` |
| 89 | [n, …] | **get/set register-like values on AudioDevice**: `b0(n, args)` returns
  values (also the `get` path, `y0/j.M1 case 89`); `p1(n, keys, vals)` sets |
| 91 | [on, bit<128] | 128-bit state mask (mute bits? `BitSet f18140j`), `s0(16384, v)` |
| 95 | [v] | **`AudioDevice.A(v)` — beep/UI-sound volume** (0–10), `STORE.VOLUME_BEEP` |
| 35/57 | — | handled before the switch (passthrough) |

Per-channel helpers on `AudioDevice` (module/sound/AudioDevice.java):
- `M(int ch, int gain)` — channel gain write, log-tagged `C2313` (line ~1051)
- `O(int ch, int val)` — channel volume, scale `y0(ch)` (line 1098)
- `L(int ch, int val)` (line 1032)
- `V0(int ch, int val)` — balance offset, seeded at boot from
  `sys.lsec.volume_balance_offset_<ch>` (16/20 channels, ctor line 722)
- `P(int 0..3)` — select stored register-array group (A0/B0/C0/D0) → `y0.h.o(a,b)`
- `N()` — next stored channel config (cycles `SparseArray<int[]> f15056b`)
- `Q0(int[] table)` — install static gain table `G0` (used by `E()`/`F0()`)

### 2.3 STORE settings (EQ/scene values)

`AudioDevice.STORE` enum (~110 entries) is the per-setting value store, e.g.
`P2BASSON, P2BFFREQ/GAIN (L=0x20000?R=0x40000), SURRON, SURRGAIN, HPFFA/B,
IIRA/B, BAL_FADE, SPEAKER_GAINS, NOISE_GATE, SOUND_3D, VOCALS,
FREQ_CUT_5_1CH/2WAY/3WAY, SPK_PHASE, OPTICAL_*, EQ_CUSTOME_ONE..SEVEN(_EX),
VOLUME_BEEP, VOLUME_OFFSET(_UI), DLY_MIXER_*`.
Values are read back from the MCU on load (`h0` thread `f15092t`,
`Z(STORE, int[])`) and written with `G0(STORE, int)` / `H0(STORE, int[])`.

### 2.4 Chip selection (what this device runs)

`y0.h.V(moduleId)` (y0/h.java:601) constructs the active `AudioDevice`. Chip is
chosen from `ro.sys.audio_ic` or `persist.sys.syu.audio` (`n0/d4.o3`,
log `"loadAudio type : " + str`):

| id | class | notes |
|---|---|---|
| 1 | C3702 | 3 bands |
| 2 | C8288 | 7 bands |
| 6 | C32107(16,3) | |
| 7 | module/sound/a (13,3) | "7602" |
| 8 | **C2313** | **this device** — `persist.sys.syu.audio=2313`, 4 inputs (IN1–IN4), regs: VOL(0), SW(64), BASS(96), TREBLE(112), FL(128), FR(160), RL(192), RR(224); ctor `super(2,1)` |
| 9 | C7729 | |
| 10 | C32107S(27,3) | |
| 11 | C7604 / C7604_NAVI_DIR | `persist.lsec.navileft==1` → NAVI_DIR |
| 12/17/18 | DU561 / DU561NEW / DU561NEW2 | |
| 13/14 | C7738 / C7738FC | |
| 15 | C7738NOR7870(_TDM) | `sys.lsec.tdm` |
| 16 | C7739_48 / C7739 / C7739_QC | `sys.lsec.dspfs`, `sys.lsec.ext_dsp` |
| 20 | C7738NOR_QUALCOMM / _QC | `sys.lsec.ext_dsp` |
| 21 | C7739CH8 | 8 ch |
| 4 | y0.k | |
| 5 | y0.c | |
| 3/19/def | y0.e | no-audio base |

EQ is `super(bandCount, paramCount)` — e.g. C2313 = 2 bands × 1 param.

### 2.5 Relevant system properties (verified on device)

```
persist.sys.syu.audio          = 2313        # chip select (AUDIO_IC)
persist.lsec.af_timeout        (unset)       # AUDIO_FOCUS_TIMEOUT
sys.lsec.volume_duck           = -1          # SYSTEM_VOLUME_DUCK
sys.lsec.audio_stream_max_limit_  (per-src)  # AUDIO_STREAM_MAX_LIMIT
sys.lsec.eqconfig                            # EQ_CONFIG
sys.lsec.volume_offset / vol_ui_offset      # MAIN_VOLUME_OFFSET(_UI)
sys.lsec.volume_balance_offset_<ch>         # VOLUME_BALANCE_OFFSET (per channel)
sys.lsec.eq_multi_custome                        # EQ_MULTI_CUSTOME
sys.lsec.button_effect_enable / _custom        # BUTTON_SOUND_EFFECT_*
sys.fyt.bluetooth_type       = 8             # BT chip type (affects A2DP handling)
persist.lsec.enable_a2dp     = true
sys.fyt.cpstate              = 1             # CarPlay state
persist.fyt.ValueForEQ / ValueForBass / ValueForSurround   # preset values
persist.audio.mic.senstivity                    # mic sensitivity (h0.b.a())
syu.bt.show.pip                                 # BT pip behavior (u0/a.c)
persist.sys.syu.thirdplayer                     # third-party player pkg (u0/a.i)
ro.fyt.platform = 825, ro.fyt.mcu_type = 1      # → MCU serial /dev/ttyS3 (115200)
```

---

## 3. Test-app attack surface

### 3.1 Binder (preferred — same path the BT app uses)

- **Service:** `com.syu.ms/app.ToolkitService` (bound by class name; the BT app
  binds it with `intent.setClassName("com.syu.ms", "app.ToolkitService")`,
  `com/lsec/core/ipc/Conn.java:10`).
- **Toolkit interface:** `com.syu.ipc.IRemoteToolkit`
  - transact **1**: `int module` → returns module `IBinder`
  - module ids: main 0, radio 1, **bt 2**, dvd 3, **sound 4**, ipod 5, tv 6,
    canbus 7, tpms 8, dvr 9, steer 10, customer 11, obd 12, test 13, can.up 14,
    amp 15, emitter 16, gsensor 17, gestrue 18
- **Module interface:** `com.syu.ipc.IRemoteModule`
  - transact **1**: `cmd(int cmd, int[] ints, float[] flts, String[] strs)`
  - transact **2**: `get(int id, …) → {int[] ints, float[] flts, String[] strs}`
  - transact 3/4: callback register/unregister
- **Main module (id 0):** `cmd 0, [appId]` → sets focus (§1.4); `get 0` →
  `[currentAppId]` (u0/i.java:477). Other main cmds: 1..13 = u0.d.{f,r,j2,z0,G,
  I,E,n2,l2,Q,S,U,y} (navi/obd/etc.).
- **Sound module (id 4):** table in §2.2.

Minimal client (raw Parcel, no AIDL — AIDL stubs from the BT app work too, see
`/root/bt/jadxout/sources/com/syu/ipc/IRemoteModule.java`):

**VERIFIED LIVE** (12-06, device u8581): `bindService` to `com.syu.ms/app.ToolkitService`
succeeds even for a debug-signed non-system app (the exported service does not
check signatures); main/sound modules bind; `get 0` returned current appId 10
(carlink); `cmd 0 [10]` echo produced `E Qin: UI Change AppId to 10` in the master
service logcat. Working test app: `/root/audiofocus-test` (APK in `out/`).

```java
Intent it = new Intent().setClassName("com.syu.ms", "app.ToolkitService");
bindService(it, conn, 0);
// onServiceConnected:
Parcel d = Parcel.obtain(), r = Parcel.obtain();
d.writeInterfaceToken("com.syu.ipc.IRemoteToolkit");
d.writeInt(4);                       // sound module
IBinder tk = binder;  tk.transact(1, d, r, 0); r.recycle();
// r has the module binder
```

> Permissions: `com.syu.ms` runs `android.uid.system` but the `app.ToolkitService`
> exported service binds for any app on this build (verified). If a future build
> adds signature checks, sign with platform key or install as priv-app in `/oem/app`.

### 3.2 Reading current state (no root needed)

- `logcat`: `Qin|Appid` (`to Appid:`, `UI Change AppId to`), `sound`
  (`audioType = N`), `BT` (`BT write data: AT#…`), `MCU` (`Send to Mcu Data:`).
- `getprop persist.sys.syu.audio` etc.
- With root: MCU serial is `/dev/ttyS3` @115200 (frames `AT#<payload>\r\n`),
  MCU detect cmd `148,170`.

### 3.3 Broadcasts (no binder needed)

`app.Receiver` (registered at boot, priority 1000) accepts:
- `com.eryanet.a2dp.acquire` / `.release`
- `com.carnet.vt.a2dp.start` / `.stop`
- `net.easyconn.a2dp.acquire` / `.release` (if EasyConn plugin active)
- `com.zjinnova.zlink` (release 3/10 → 0)
- `com.glsx.navi.voip` (extra `status`) → OBD appId 16
- `android.intent.action.RADIOTAENTER` / `RADIOTAEXIT`

⚠️ The broadcast path for a2dp.acquire only fires when
`f1880c.h()` is true (play-status strategy, feature ≥ 13). On this device it is
**not** active (no `persist.lsec.*` play-status props set) — so prefer the
binder or test both.

### 3.4 Android audio focus part

Replicate `Page_Av`: `AudioManager.requestAudioFocus(listener, STREAM_MUSIC,
AUDIOFOCUS_GAIN)` (+ `MediaPlayer.setAudioStreamType(2)` for the actual A2DP
sink). Alone this is insufficient — appId must also be 3 (or whatever "music"
channel your fix maps to).

---

## 5. Channel configuration: appId → source → DSP ("what is ch0–3?")

There are **three independent layers**; all are configurable, two from the test app.

### 5.1 Layer 1 — appId → audio source

`y0.f.f18085z0[appId]` (20 entries) maps each focus channel to a **48-entry
audio-source index**. Live values on this device (set at boot by `n0/d4` /
`chip/Chip` / `n0/u`):

```
appId 1 (radio)  -> src 0 "radio" (or 6 "player", per Chip.java:855-864)
appId 2 (BT HFP) -> src 6 "player"   (RDA) or src 2 "btphone" (INNER BT)
n0/d4:  [2] = 6, [3] = 6   if sys.fyt.bluetooth_type in {1,8} (RDA, this device = 8)
        [2] = 2, [3] = 3   otherwise (btphone / btav)
appId 7/15       -> src 6 "player" / src 1 "dvd"
```

The 48 sources, indexed by name (`y0/h.f0()`):

```
 0 radio   1 dvd     2 btphone  3 btav     4 ipod     5 aux
 6 player  7 navi    8 tv       9 car.btphone  10 car.usb  11 car.radio
```

### 5.2 Layer 2 — per-source volume (the big one)

`y0.f.f18079w0[source]` (48 entries, **0–20 scale**) = default/main volume for
each source. Seeded from system properties at boot (`m1/c.q()`):

```
ro.fyt.def.sb.<name>   for name in {radio,dvd,btphone,btav,ipod,aux,player,navi,tv,
                                    car.btphone,car.usb,car.radio}   (0-20)
```

Runtime control — **sound module cmd 12** (`y0/h.g0()`):

```java
// binder: sound.cmd(12, [source, vol])   vol clamped 0..20
y0.h.g0(src, vol)  // writes prop, MCU id 82+src, DSP y0.e.m(src,vol), then M()
```

**VERIFIED on device (via test app):** `sound.cmd(12, [6, 5])` changed the
live source volume and the master service logged the full per-source state:
`vol = 5  volBt = 36 ;volPlayer = 0 ;volNavi = 36 ;volVa = 7 ;volFm = 0
;volNotify = 5 appid : 15`. Note the master logs per-source volumes in its own
0–36 space while cmd-12 input is clamped 0–20 (scaled through chip tables).
`ro.fyt.def.sb.*` are NOT set on this unit (defaults used).

This is the per-channel knob that survives across focus switches: when focus
moves to appId A, the service calls `e.m(f18085z0[A], f18079w0[f18085z0[A]])`.

### 5.3 Layer 3 — DSP (C2313) registers & speaker mapping

C2313 = 2 EQ bands (bass/treble) × 1 param, but the chip itself has **4 DSP
inputs (IN1–IN4)** and 8 gain registers:

```
REG:  VOL(0)  SW(64)  BASS(96)  TREBLE(112)  FL(128)  FR(160)  RL(192)  RR(224)
      gain 0-31 (table L0 = {0,0,0,0,0,0,0,0,0,3,6,9,12,16,20,24,31})
```

**AppId → DSP input** (`C2313.F()` + `a(appId)`): on focus change the input
selector register `SW|IN` (E1) is set from `f15060d[appId]`:

```
IN1 <- appIds 1,2,4,5,8,9,10,11,12,13,14,15,16   (radio/dvd/bt/ipod/tv/aux/…)
IN2 <- appId 3  (BT A2DP music)
IN3 <- appId 6,7 (media player / navi)
IN4 <- unused
```

**DSP input → speakers** (`C2313.F()`, 17 channels of the MCU mixer):
```
IN1 -> mixer ch 0,1 (FL/FR)
IN2 -> mixer ch 2,3
IN3 -> mixer ch 4,5,6,11,12,13
IN4 -> mixer ch 7,8,9,10,14,15,16
```

Speaker gains FL/FR/RL/RR (F1/G1/J1/K1) follow the per-source volume on every
volume change (`C2313.j()`, log `bal/fade`), with balance/fade offsets from
`sys.lsec.volume_balance_offset_<n>`. Bass/Treble via sound **cmd 9**
(band 0=bass, 1=treble). Subwoofer level per source (`C2313.m()`, table N0
{24,16,8,0}); **navi-mix** (r0, "isSupportNaviMix") ducks navi into the sub when
media plays — this is a real hardware mixer path (IN3+INx simultaneously).

### 5.4 Multi-channel testing plan (app supports)

1. **All sources audible one at a time, independently leveled**: pick source in
   `f18085z0` (focus appId), set each source's level with **cmd 12** [src, vol].
2. **Simultaneous output**: the only built-in simultaneous path is navi-mix
   (IN3 navi + current source). For a true multi-source mix the MCU mixer table
   (17 ch, §5.3) would need extra routing — probe states 160/161 (§4) or patch.
3. **Live monitor**: `logcat -s C2313 soundMute main` + `getprop ro.fyt.def.sb.*`
   (values persist after cmd 12 writes).

---

## 4. Toward a "single passthrough focus" (goal)

> **VERDICT (measured on the unit, 2025): a universal sink is not achievable on
> C2313.** Radio and BT have never been observed playing at the same time, and
> the code explains why: the chip's input selector is a 2-bit register field
> holding one of four inputs, with no downmix. See §5.1.
>
> The practical solution is a **BT-priority event-driven router**, not a pin.
> See §6.

Current architecture: **one** appId at a time; the MCU routes that channel
through the DSP chain and mutes the rest (A2DP mute is explicit: `h0.b.a0()`
"muteA2dp … VA/VB", h0/b.java:461). To get *all* audio through simultaneously
with independent levels, options in increasing invasiveness:

1. **Emulate the music tab permanently** (binder cmd 0 → appId 3 + hold focus)
   — only gives A2DP, not "all at once".
2. **Find an MCU passthrough state**: the state table `f17288h` has 18 entries;
   the MCU may have an unexposed "mix all" state (test raw `k.s(1,0,N)` values
   16–44 by writing to the sound module or serial with root; observe `AT#`
   logs + speaker output).
3. **Patch `u0.a.c()`** in `com.syu.ms` (smali) to bypass the single-appId
   mutex — e.g. stop writing `k.s(1,0,…)`, or map appId→state to always-on
   mixing states, and use sound-module cmds 9/18/20/27 + balance props for the
   per-channel levels. The repo already supports APK rebuild
   (see `docs/rebuild.md`).
4. **BSP/MCU firmware**: the real mixer logic lives on the MCU; a "mix" mode
   flag (cmd id 160/161 pair in `y0.h.u0(-5)` — `k.s(1,0,160/161)` — looks like
   an A2DP-mix on/off pair and is worth probing first).

Promising existing knobs to probe:
- `k.s(1,0,160)` / `(1,0,161)` — A2DP mix off/on (`y0/h.u0(-5)`)
- `k.s(1,0,144/145)` — BT audio substate 0/1 (`y0/h.b0`)
- sound cmds 9/18/20/27 per-channel gains; `sys.lsec.volume_balance_offset_<ch>`
- `sys.lsec.volume_duck` (currently -1), `persist.lsec.af_timeout`

## 5.1 Why "all at once" is impossible on C2313 (verified)

`module/sound/C2313.java` — three setters share one bitfield, `REG.SW = 64`
(0x40), held in `f15185f1` and pushed with `N1()` (MCU cmd 68):

| Setter | Mask | Bits | Meaning |
|--------|-----:|-----:|---------|
| `E1(input)` | `& -4` | [1:0] | **input select**, 0..3 = IN1..IN4 |
| `I1(loud)`  | `& -5` | [2]   | loudness |
| `H1(mix)`   | `& -25`| [3:4] | mix / SW level | → `N0 = {24,16,8,0}` |

`E1` is `narrow` by construction: it writes exactly one of four input codes, so
the MCU can feed **one** analog input to the DSP at a time. `H1` only scales
that one already-selected input (mix level for the navi-voice duck), it does not
add a second source. Therefore radio (IN2) and A2DP cannot both be audible.

Corroborating evidence:

- Output routing matrix is fixed, `AudioDevice.F()` inherited by C2313:
  `L0(0,IN1) L0(1,IN2) L0(2,IN1) L0(3,IN1) L0(4,IN3) L0(5,IN3) L0(6,IN3)`
  `L0(7,IN1) … L0(16,IN1)` — 17 outputs, 4 inputs, no summing stage.
- `f18085z0[appId]` (appId → input channel) is declared `new int[20]` in
  `y0/f.java:280` and **has no initialiser**; it is only ever written for
  index 1 (`chip/Chip.java:855-864`) and 7 (`g/m.java:36`, `g/l.java:45`).
  So every appId except radio maps to input `0` = IN1. Radio is the only appId
  with a dedicated input, which is exactly why radio can never coexist with
  anything else.
- `AudioDevice.R()` computes `mixOn` from `f.f18064p` (stream-player-lose) and
  `r0(mixVol)`; on this unit `mixOn = false` in every observation, including
  while appId 3 was held and while sound cmd 19 was toggled.

Chips that *can* mix (C32107/C7604/C8288) are routed differently in
`n0/d4.java:H3()` — several appIds are mapped to distinct channels there. On
C2313 the same function only sets the pass-through flag
(`S0()`, `n0/d4.java:1085-1095`), never multi-input routing.

## 6. Practical fix: BT-priority event router

Because only one source can be audible, the useful behaviour is to make BT win
*when there is actually something to hear*, driven by events rather than by a
pin (a pin starves radio and steals audio the user is listening to).

`com.syu.ms` pushes state changes to any client that calls
`IRemoteModule.register(callback, updateCode, 1)` (transact 3) with an
`IModuleCallback` Binder (desc `com.syu.ipc.IModuleCallback`, transact 1 =
`H0(updateCode, int[], float[], String[])`). Verified working.

BT module (moduleId 2) update codes, from
`com.lsec.core.util.data.FinalBt`:

| Code | Constant | Notes |
|-----:|----------|-------|
| 9  | `U_PHONE_STATE` | 0 disc, 1 link, 2 conn, 3 dial, **4 ring**, **5 talk** |
| 12 | `U_TALK_TIME` | ms, >0 = in call |
| 13 | `U_BTAV_PLAY_STATE` | 1 playing — **sticky, do not trust as "audible now"** |
| 20/21 | `U_AUTOPICK(+_REMAIN)` | incoming-call activity |
| 31 | `U_BT_POWER_ON` | BT radio state |
| 33 | `U_BTRING_PERCENT` | ring volume ramp |

Policy implemented in the test app's `RouterService`:

- ring / in call → `main.cmd0 [2]` (phone always wins)
- A2DP playing → `main.cmd0 [3]` (BT media wins over radio)
- idle → `main.cmd0 [0]`, **only if we claimed the source**, so the stock
  focus logic is never fought
- on incoming ring, play a local ringtone with
  `USAGE_NOTIFICATION_RINGTONE` so calls are audible even when the phone's own
  tone never reaches the HU sink

### Pitfall: registration replays cached values

`register()` immediately replays the master's cached values. `U_BTAV_PLAY_STATE`
is sticky across sessions and also flips on mere media-session presence, so
acting on the first burst **steals the source the user is actually listening
to** (observed: router claimed appId 3 on start and cut off playing audio).
Seed state from the first burst, act only on subsequent transitions, and never
claim on startup.

### Command encoding pitfall (cost hours of false results)

`IRemoteModule.cmd` is `cmd(int cmdId, int[] ints, float[] flts, String[] strs)`
at transact 1. The cmdId is a **separate `writeInt`**; putting the command code
inside the int array makes the master receive `cmd:0, ints[code, args...]`, and
sound cmd 0 means *set absolute volume*. Every probe then silently acted as
"set volume to <code>" and looked like a no-op. Correct sequence:

    d.writeInterfaceToken("com.syu.ipc.IRemoteModule");
    d.writeInt(cmdId);
    d.writeIntArray(args);
    d.writeFloatArray(null);
    d.writeStringArray(null);

## 7. Why alerts were silent (measured, 2025)

Two independent faults, both now fixed:

### 7.1 The system sound settings are NULL

On this firmware:

    settings get system notification_sound  -> null
    settings get system ringtone            -> null
    settings get system alarm_alert         -> null

`RingtoneManager.getDefaultUri(type)` therefore returns a URI that resolves to
**nothing**: `Ringtone.getTitle()` reported `Default (None)`. Calling `play()` on
it succeeds silently — which is exactly why no tones were ever heard even though
the code ran. Any app relying on the default alert URI is silent on this unit.

Fix: verify the resolved default actually has a title, else fall back to a
concrete existing file. Real paths on this unit:

    /product/media/audio/ringtones/Andromeda.ogg   (ringtone)
    /product/media/audio/notifications/Adara.ogg   (notification)
    /system/media/audio/ringtones/fyt.ogg          (NOT /product - that path is empty)

Setting them explicitly also repairs stock notifications:

    settings put system notification_sound /product/media/audio/notifications/Adara.ogg
    settings put system ringtone         /product/media/audio/ringtones/Andromeda.ogg
    settings put system alarm_alert      /product/media/audio/ringtones/Andromeda.ogg

### 7.2 U_PHONE_STATE never reports RING

`FinalBt.U_PHONE_STATE` (update code 9) is documented with 4 = RING, but on this
unit the observed value distribution is only 0, 1, 2, 3, 5 — **4 never occurs**.
Incoming calls appear directly as 3 (dial) and then 5 (talk). A handler that
fires the ringtone only on `state == 4` is dead code on this head unit; treat
3 as ringing as well.

### 7.3 Alerts do not need a source switch

Measured with `ToneGenerator` on `STREAM_NOTIFICATION` at 100%:

| appId | source | beeps heard |
|------:|--------|-------------|
| 0 | none/idle | yes (3/3) |
| 3 | BT A2DP | yes (all) |

Android-side audio is audible whether or not BT owns the MCU input, so an alert
tone can be played **on top of** whatever source is selected. No appId switch is
required to deliver an alert — switching is only needed to make the phone's own
audio (call/media) audible.

### 7.4 sound cmd 8 is a beep *setting*, not a tone

`h.r()` / sound module cmd 8 maps to MCU key 83 (off) / 84 (on) and toggles the
**touch beep setting**. It does not emit a one-shot tone, and the MCU echoes the
new state back. Sending `cmd8 [1]` therefore silently enables beep-on-every-tap.

## 8. Related MCU keys worth knowing

| Key | Sent by | Effect |
|----:|---------|--------|
| 83 / 84 | `y0.h.r()` (sound cmd 8) | touch beep off / on (setting) |
| 144 / 145 | `y0.h.b0()` (sound cmd 9) | BT audio substate off / on |
| 160 / 161 | `y0.h.u0(-5)` | A2DP mix off / on |
| 147 / 146 | `y0.h` (pair) | another on/off pair |
| 150 / 151 | `u0.d.f1()` | another on/off pair |
| 231 | `y0.h.u0(default)` | main volume report |
