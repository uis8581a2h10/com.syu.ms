# RESUME CHECKPOINT — audio focus work (write at restart)

## Status
- /root/mainserver/AUDIO_CONTROLS.md — written & pushed (main, 01afa94)
- /root/audiofocus-test — v2 app BUILT+INSTALLED (apk in out/), repo pushed dev @ 0.1.2
- test.sh driver written at /root/audiofocus-test/test.sh — NOT YET RUN successfully
  (previous taps were contaminated by the floating terminal window; screen was
  also turning off — fixed via settings put system screen_off_timeout 600000)

## Next steps
1. adb -s localhost:5555 shell "settings put system screen_off_timeout 600000; input keyevent 26"
2. cd /root/audiofocus-test && ./test.sh  — the full consolidated pass
   (appId set/read, Vol+/Vol+5, src6 vol cmd12, C2313 EQ cmd9, 7604 EQ cmd1
    G0..G12 13-band, balance cmd1, navimix cmd9, surround cmd30, raw cmd28)
3. Judge results by MASTER-side logs, not app-side "sent":
   - `00 >>>` (sound module entry, y0/j.N2) — proves command received
   - `E Qin: to Appid / UI Change AppId` — main module
   - `soundMute` / `c32107 mainVolTob` / `D sound: vol=…` — DSP effect
4. If sound-module cmds show `00 >>>` in master but no DSP effect:
   - likely moduleId mismatch (this unit: persist.sys.syu.audio=2313 but logs
     tag "c32107" from AudioDevice base class — ambiguous which AudioDevice is
     actually instantiated). Force-set chip:
     `adb shell su -c 'setprop ro.sys.audio_ic 2313'` needs reboot; or
     `setprop persist.sys.syu.audio <N>` then restart com.syu.ms process.
   - C2313 EQ is only 2 bands (super(2,1)); 13-band only exists on
     module/sound.a (7602) and C773x chips. If unit really runs C2313,
     13-band EQ cannot exist natively — confirm with user what they expect.
5. Key command semantics (verified from source):
   - binder: toolkit t1=module_id -> IBinder; module t1=cmd(cmdId, int[], float[], str[]);
     t2=get. Null arrays = writeInt(0).
   - main mod0: cmd0 [appId], get0 -> [appId]. WORKS (user confirmed appId=3).
   - sound mod4 y0/j.N2: cmd0 vol±(h.u0), cmd1 (h.h? no—see y0/j case1 h.i? →
     actually: case1=h.i(int,int)?? NO: y0/j case1 -> h.p? VERIFY: y0/j.N2 case 1
     calls i.h(iArr[0], iArr[1]) where i = ??? — I mapped case1=h.p earlier but
     code shows `i.h(...)`. i = some helper. CONFIRM before documenting.)
   - sound case2 = i.j (mode), case4 h.I (field k.s(1,10,128-131)), case5 h.T
     (loud), case6 h.g0(idx,val), case7 h.k (k.s(1,0,86/87)), case8 h.r (beep
     k.s(1,0,83/84)), case9 h.b0 (k.s(1,0,144/145) A2DP substate), case10 h.d0,
     case11 h.c0, case12 h.D, case13 h.m, case14 h.B, case15 AudioDevice.L,
     case16 i.l, case17 i.n, case18 i.p, case20 h.n (navimix vol), case21 h.k0,
     case22 (f.U0 loud), case23 h.n0, case24-33 FALL THROUGH to b3() — NOT D()!
     IMPORTANT: b3() is the D(int,...) dispatcher for 24+ (7604 set).
     case35/36/57/60/67/73/86/89/91/92/95 special-handled up top.
   - 7604 EQ app set (com.syu.eq, module 4): C_EQ_GAIN=1 [band0-12,gain0-24],
     C_EQ_MODE=2 (0 custom,2 rock,3 soft,4 classic,5 pop,6 hall,7 jazz,8 cinema),
     C_EQ_CF=15, C_EQ_Q=16, C_SB=6, C_VOL=0, C_NAVI_MIX=9, C_EQ_TYPE=35,
     EQ_CUSTOMIZED=72. 7604 app does cmd(1, band, gain) per band.
6. Open questions to resolve in test:
   - Do sound cmds reach master (`00 >>>`)? (previous attempts inconclusive —
     app-side log showed "sent" but master-side grep came up empty; possibly
     grep pattern/clear race or display-off missed taps)
   - Does Vol+ actually move volume (user says only appId works)?
   - User said "eq doesn't work, should be 13 band" — device's EQ app is the
     7604 variant (13-band) but chip prop says 2313 (2-band). Mismatch is the
     suspect: either chip prop is wrong or y0.h.V(8) not the running module.
     Check running module: grep logcat for "Sound moduleId = " (logged in
     y0.h.V) from boot, or setprop + restart.

## Key paths
- master deobf: /root/mainserver/analysis/deobf
- BT app: /root/bt/jadxout/sources
- EQ app: /root/eqapp/jadxout/sources (FinalSound.java = command table)
- test app: /root/audiofocus-test (build: see README)
- device: adb -s localhost:5555, su via `su -c`
- chip: C2313 (persist.sys.syu.audio=2313), platform 825, BT type 8 (RDA)
