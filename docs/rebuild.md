# Rebuilding / deploying a patched APK

## Constraints

`com.syu.ms` is a **system-privileged** package:

- `android:sharedUserId="android.uid.system"` — it runs in the system uid.
- It must be installed as a system app (in `/system/app` or `/system/priv-app`)
  or via a platform-signed update, matching the framework's signature.
- It bundles a private copy of Android framework classes; it is not a normal
  installable app.

Therefore **do not** attempt a normal `adb install` of a rebuilt APK. You need
the unit's platform signature and its update mechanism.

## Two rebuild strategies

### A. Smali-level patch (recommended for small fixes)

Edit the smali in `app/src/main/smali/` and rebuild the APK with apktool,
**keeping the original signature** is not possible with apktool — apktool
resigns with a test key. For system apps you must re-sign with the platform key
(the unit's `platform.pk8`/`platform.x509.pem`), or use a custom ROM/OEM update
that signs it.

Workflow:

```sh
apktool b app/src/main/smali_dir -o com.syu.ms-patched.apk
# sign with platform key
java -jar apksigner.jar sign \
  --key platform.pk8 --cert platform.x509.pem \
  --out com.syu.ms-patched-signed.apk com.syu.ms-patched.apk
# push to /system/priv-app/com.syu.ms/ on the rooted unit
adb push ... /system/priv-app/com.syu.ms/com.syu.ms.apk
```

### B. Java-level patch (then rebuild via dex + apktool)

1. Edit the decompiled Java under `app/src/main/java/` (or the deobfuscated
   copy under `analysis/deobf/`).
2. Compile to classes, dex to `classes.dex`/`classes2.dex`, and repackage with
   apktool/sign.
   - Recompiling obfuscated source that uses hidden/internal framework APIs is
     non-trivial; a proper build requires a `platform-<api>` android.jar
     containing the internal classes the app links against.

## Environment on this machine

- `adb` at `localhost:5555` (rooted).
- `apktool` 2.7.0, `jadx` 1.5.6, `java` 25.
- Device build `com.syu.ms.device.base.apk` (26.1015) pulled to `artifacts/`.

## Practical path for a service fix

Because this is an obfuscated, system-uid app, the lowest-risk fixes are
**behavioral** ones you can make in smali directly on the head unit, verified
with logcat, then propagated into the Java tree for documentation. For a fix
you intend to keep, the recommended order is:

1. Reproduce the bug and capture logcat (`docs/bugs.md`).
2. Identify the smali method responsible (use the decompiled Java as a map).
3. Patch the smali in `app/src/main/smali/`.
4. Rebuild, sign with the unit's platform key, push to the unit.
5. Verify, then record the fix in the Java tree + `docs/bugs.md`.