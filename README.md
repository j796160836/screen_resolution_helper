# Screen Density Helper

[English](#english) | [繁體中文](#繁體中文)

---

## English

An Android app for changing the screen density (DPI) without a computer every time.

It was built for **UIS7870 (7870sc) car head units with a 2K (2000×1200) panel**, whose stock firmware ships with a density meant for lower-resolution screens. It works on any Android 7.0+ device: other head units, phones, tablets, and TV boxes.

### Features

- **Slider + fine-tune**: the slider moves in steps of 10, the `−` / `+` buttons move in steps of 1, and you can tap the value to type it in.
- **Quick presets**: standard values (120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640) plus the factory value.
- **Device-aware range**: the slider range is computed from the device's factory density, so it fits any screen.
- **Layout preview**: shows the resulting *smallest width* in dp and whether apps will use a phone, small tablet, or tablet layout.
- **Safe apply**: after applying, you have 15 seconds to tap **Keep**. Otherwise the previous density is restored automatically.
- **Apply on boot**: optionally re-applies the confirmed density after every boot, for firmware that resets it.
- **No root required**: uses a one-time ADB permission grant. Root is also supported.
- Adaptive layout for portrait and landscape. Available in Traditional Chinese and English.

### Requirements

- Android 7.0 (API 24) or later
- **One** of the following:
  - A computer with [ADB](https://developer.android.com/tools/adb), used once to grant a permission (no root needed)
  - A rooted device (`su` available)

### Installation

1. Install the APK (from a build, or `adb install app-debug.apk`).
2. **Grant the permission** (skip this if your device is rooted):
   1. On the device, open **Settings → Developer options** and enable **USB debugging**. You can also use **Wireless debugging** and then `adb connect <device IP>:<port>`.
   2. On your computer, run:
      ```
      adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
      ```
   3. Open the app and tap **Re-detect**. The status should show **✅ ADB grant**.

   The grant survives reboots. It is only lost if the app is uninstalled.

### Usage

1. Pick a density with the slider, the presets, or by typing a value.
2. Check the smallest-width preview.
3. Tap **Apply**, then tap **Keep** within 15 seconds.
4. Optionally, turn on **Apply on boot**.

**Example (UIS7870 2K head unit):** 2000×1200 at the factory density of 240 gives 800 dp. At **320** it gives 600 dp, which is a small-tablet layout.

To undo everything, tap **Reset to factory**.

### Recovery

If a bad value makes the screen unusable:

- Don't touch anything. It reverts automatically after 15 seconds.
- Or run this from a computer:
  ```
  adb shell wm density reset
  ```

### Known limitations

- Open the app **once** after installing. Until then, Android won't deliver the boot broadcast to it.
- Many head units sleep instead of shutting down when the ignition is off, so the boot apply won't run on those starts. The density setting itself is normally kept anyway.
- Some ROMs (e.g. MIUI) require allowing **Autostart**, and need **USB debugging (Security settings)** enabled for the ADB grant.
- Only the main display is changed.
- Some launchers or apps may look odd at non-standard densities.

### Tested on

| Device | Android | Result |
|---|---|---|
| UIS7870 (7870sc) head unit, 2000×1200 | 13 | ✅ ADB grant, apply, auto-revert, apply on boot |
| Emulator (Pixel-class phone, 1080×2400) | 16 (API 36) | ✅ ADB grant, apply, auto-revert, apply on boot |

The root backend and Android 7–12 have not been tested yet.

### How it works

- **ADB grant (no root):** `WRITE_SECURE_SETTINGS` lets the app call the hidden `IWindowManager.setForcedDisplayDensityForUser()` API through reflection. This is the same call that `wm density` uses. [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass) is used on Android 9+.
- **Root:** runs `su -c "wm density <dpi>"`.
- **Boot:** a `BroadcastReceiver` listens for `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED`, and vendor `QUICKBOOT_POWERON` broadcasts. Settings are kept in device-protected storage so they can be read before the first unlock.

### Building

```
./gradlew assembleDebug        # APK at app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest    # unit tests
```

### License

[MIT](LICENSE)

---

## 繁體中文

免電腦就能調整 Android 螢幕密度（DPI）的工具 app。

原本是為 **UIS7870（7870sc）2K（2000×1200）螢幕版車機**開發的。這類車機的公版韌體沿用低解析度螢幕的密度設定，與 2K 面板不符。本 app 也適用於任何 Android 7.0 以上的裝置，包含其他車機、手機、平板、電視盒。

### 功能

- **滑桿＋微調**：滑桿每格 10，`−` / `+` 每次 1，點數值可直接輸入。
- **快速選項**：Android 標準值（120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640）與原廠值。
- **依裝置調整範圍**：滑桿範圍依原廠密度自動計算，各種螢幕都適用。
- **版面預覽**：顯示套用後的「最小寬度」（dp），以及 app 會使用手機、小平板或平板版面。
- **安全套用**：套用後 15 秒內需按「保留」，否則自動還原成原本的密度。
- **開機自動套用**：可選擇每次開機重新套用已確認的密度，適用於開機會重設密度的韌體。
- **免 root**：用 ADB 授權一次即可，也支援 root。
- 直式、橫式自適應版面，支援繁體中文與英文。

### 需求

- Android 7.0（API 24）以上
- 以下**擇一**：
  - 有 [ADB](https://developer.android.com/tools/adb) 的電腦，只需授權一次（免 root）
  - 已 root 的裝置（可使用 `su`）

### 安裝

1. 安裝 APK（自行建置，或 `adb install app-debug.apk`）。
2. **授權**（已 root 可跳過）：
   1. 在裝置上開啟「設定 → 開發者選項」，啟用「USB 偵錯」。也可以用「無線偵錯」，再執行 `adb connect <裝置IP>:<通訊埠>`。
   2. 在電腦執行：
      ```
      adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
      ```
   3. 開啟 app，按「重新偵測」，狀態應顯示「✅ ADB 授權」。

   授權在重開機後仍有效，只有解除安裝 app 才會失效。

### 使用方式

1. 用滑桿、快速選項或直接輸入，選擇密度。
2. 確認最小寬度預覽。
3. 按「套用」，並在 15 秒內按「保留」。
4. 視需要開啟「開機自動套用」。

**範例（UIS7870 2K 車機）**：2000×1200 在原廠密度 240 時為 800 dp；設為 **320** 時為 600 dp，屬於小平板版面。

要全部還原，按「還原原廠」。

### 救援

如果設錯導致畫面無法操作：

- 什麼都不要按，15 秒後會自動還原。
- 或在電腦執行：
  ```
  adb shell wm density reset
  ```

### 已知限制

- 安裝後需先**開啟 app 一次**，系統才會把開機通知傳給它。
- 多數車機熄火時是休眠而非關機，這種情況下發動不會觸發開機套用。不過密度設定本身通常會保留。
- 部分 ROM（如 MIUI）需另外允許「自啟動」，ADB 授權需開啟「USB 偵錯（安全設定）」。
- 只調整主螢幕。
- 部分桌面或 app 在非標準密度下版面可能不太正常。

### 測試紀錄

| 裝置 | Android | 結果 |
|---|---|---|
| UIS7870（7870sc）車機，2000×1200 | 13 | ✅ ADB 授權、套用、自動還原、開機自動套用 |
| 模擬器（手機，1080×2400） | 16（API 36） | ✅ ADB 授權、套用、自動還原、開機自動套用 |

Root 方式與 Android 7–12 尚未測試。

### 運作原理

- **ADB 授權（免 root）**：取得 `WRITE_SECURE_SETTINGS` 後，透過反射呼叫隱藏 API `IWindowManager.setForcedDisplayDensityForUser()`，與 `wm density` 指令使用相同的呼叫。Android 9 以上使用 [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass)。
- **Root**：執行 `su -c "wm density <dpi>"`。
- **開機**：`BroadcastReceiver` 監聽 `BOOT_COMPLETED`、`LOCKED_BOOT_COMPLETED` 及各廠的 `QUICKBOOT_POWERON` 廣播。設定存在 device-protected storage，首次解鎖前也讀得到。

### 建置

```
./gradlew assembleDebug        # APK 位於 app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest    # 單元測試
```

### 授權

[MIT](LICENSE)
