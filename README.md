<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Screen Resolution Helper is an Android utility for adjusting screen density (DPI) to change the size of interface elements and how much content fits on screen. It supports car head units, phones, tablets, and TV boxes running Android 7.0 or later. After a one-time ADB permission grant, you can make adjustments directly on the device.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-7.0%2B-17656b" alt="Android 7.0+" />
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-16708b" alt="MIT" /></a>
</p>

<p align="center">
  <strong>English</strong> ·
  <a href="docs/README.zh-Hans.md">简体中文</a> ·
  <a href="docs/README.zh-Hant.md">繁體中文</a> ·
  <a href="docs/README.ja.md">日本語</a> ·
  <a href="docs/README.ko.md">한국어</a> ·
  <a href="docs/README.es.md">Español</a> ·
  <a href="docs/README.fr.md">Français</a> ·
  <a href="docs/README.de.md">Deutsch</a> ·
  <a href="docs/README.it.md">Italiano</a> ·
  <a href="docs/README.pt-BR.md">Português (Brasil)</a> ·
  <a href="docs/README.ru.md">Русский</a> ·
  <a href="docs/README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="docs/screenshots/density-adjustment.png" alt="Density adjustment and layout preview" width="820" />
</p>

---

## Features

- **Slider + fine-tune**: the slider moves in steps of 10, the `−` / `+` buttons move in steps of 1, and you can tap the value to type it in.
- **Quick presets**: standard values (120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640) plus the factory value.
- **Device-aware range**: the slider range is computed from the device's factory density, so it fits any screen.
- **Layout preview**: shows the resulting *smallest width* in dp and whether apps will use a phone, small tablet, or tablet layout.
- **Safe apply**: after applying, you have 15 seconds to tap **Keep**. Otherwise the previous density is restored automatically.
- **Apply on boot**: optionally re-applies the confirmed density after every boot, for firmware that resets it.
- **No root required**: uses a one-time ADB permission grant. Root is also supported.
- Adaptive layout for portrait and landscape. Available in 12 languages.

## Requirements

- Android 7.0 (API 24) or later
- **One** of the following:
  - A computer with [ADB](https://developer.android.com/tools/adb), used once to grant a permission (no root needed)
  - A rooted device (`su` available)

## Download

Download the latest signed APK, `screen-density-helper.apk`, from [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) or with this [direct link](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk). Open the file on the device to install it, allowing installs from unknown sources if prompted. Or install it from a computer with `adb install screen-density-helper.apk`.

## Installation

1. Install the APK from [Download](#download), or a local build (for example, `adb install app-debug.apk`).
2. **Grant the permission** (skip this if your device is rooted):
   1. On the device, open **Settings → Developer options**, enable **USB debugging**, then connect over USB and approve debugging on the device. For [wireless debugging](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi) on supported devices, join the same Wi-Fi network, run `adb pair <IP>:<pairing-port>` with the pairing dialog open, then use `adb connect <IP>:<debugging-port>` if needed. The debugging port is shown on the main Wireless debugging screen.
   2. On your computer, run:
      ```
      adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
      ```
   3. Open the app and tap **Re-detect**. The status should show **✅ ADB grant**.

   The grant survives reboots. You do not need Shizuku. The app has no direct Shizuku integration, and starting Shizuku alone does not grant this permission.

## Usage

1. Pick a density with the slider, the presets, or by typing a value.
2. Check the smallest-width preview.
3. Tap **Apply**, then tap **Keep** within 15 seconds.
4. Optionally, turn on **Apply on boot**.

**Example (UIS7870 2K head unit):** 2000×1200 at the factory density of 240 gives 800 dp. At **320** it gives 600 dp, which is a small-tablet layout.

To undo everything, tap **Reset to factory**.

<p align="center">
  <img src="docs/screenshots/presets-and-boot.png" alt="Presets and apply on boot" width="820" />
</p>

## Recovery

If a bad value makes the screen unusable:

- Don't touch anything. It reverts automatically after 15 seconds.
- Or run this from a computer:
  ```
  adb shell wm density reset
  ```

## Known limitations

- Open the app **once** after installing. Until then, Android won't deliver the boot broadcast to it.
- Many head units sleep instead of shutting down when the ignition is off, so the boot apply won't run on those starts. The density setting itself is normally kept anyway.
- Some ROMs (e.g. MIUI) require allowing **Autostart**, and need **USB debugging (Security settings)** enabled for the ADB grant.
- Only the main display is changed.
- Some launchers or apps may look odd at non-standard densities.

## Tested on

| Device | Android | Result |
|---|---|---|
| UIS7870 (7870sc) head unit, 2000×1200 | 13 | ✅ ADB grant, apply, auto-revert, apply on boot |
| Emulator (Pixel-class phone, 1080×2400) | 16 (API 36) | ✅ ADB grant, apply, auto-revert, apply on boot |

The root backend and Android 7–12 have not been tested yet.

## How it works

- **ADB grant (no root):** `WRITE_SECURE_SETTINGS` lets the app call the hidden `IWindowManager.setForcedDisplayDensityForUser()` API through reflection. This is the same call that `wm density` uses. [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass) is used on Android 9+.
- **Root:** runs `su -c "wm density <dpi>"`.
- **Boot:** a `BroadcastReceiver` listens for `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED`, and vendor `QUICKBOOT_POWERON` broadcasts. Settings are kept in device-protected storage so they can be read before the first unlock.

## Building

```
./gradlew assembleDebug        # APK at app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest    # unit tests
```

## Publishing a release

Set these repository secrets under **Settings → Secrets and variables → Actions**.

| Secret | Value |
| --- | --- |
| `ANDROID_KEYSTORE_BASE64` | Base64-encoded release keystore file |
| `ANDROID_KEYSTORE_PASSWORD` | Keystore password |
| `ANDROID_KEY_ALIAS` | Release key alias |
| `ANDROID_KEY_PASSWORD` | Release key password |

Update `versionCode` and `versionName` in `app/build.gradle.kts`, then publish a GitHub Release whose tag points to a commit containing the workflow and version changes. The workflow builds and signs the tagged commit and attaches `screen-density-helper.apk` to that release. Use the same release signing key for updates.

## License

[MIT](LICENSE)
