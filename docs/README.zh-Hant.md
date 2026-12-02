<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  螢幕密度調整是一款 Android 工具，可調整螢幕密度（DPI），改變介面元素的大小與畫面能顯示的內容量。支援 Android 7.0 以上的車機、手機、平板和電視盒。完成一次性 ADB 授權後，就能直接在裝置上調整。
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-7.0%2B-17656b" alt="Android 7.0+" />
  <a href="../LICENSE"><img src="https://img.shields.io/badge/license-MIT-16708b" alt="MIT" /></a>
</p>

<p align="center">
  <a href="../README.md">English</a> ·
  <a href="README.zh-Hans.md">简体中文</a> ·
  <strong>繁體中文</strong> ·
  <a href="README.ja.md">日本語</a> ·
  <a href="README.ko.md">한국어</a> ·
  <a href="README.es.md">Español</a> ·
  <a href="README.fr.md">Français</a> ·
  <a href="README.de.md">Deutsch</a> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="密度調整與版面預覽" width="820" />
</p>

---

## 功能

- **滑桿＋微調**：滑桿每格 10，`−` / `+` 每次 1，點數值可直接輸入。
- **快速選項**：Android 標準值（120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640）與原廠值。
- **依裝置調整範圍**：滑桿範圍依原廠密度自動計算，各種螢幕都適用。
- **版面預覽**：顯示套用後的「最小寬度」（dp），以及 app 會使用手機、小平板或平板版面。
- **安全套用**：套用後 15 秒內需按「保留」，否則自動還原成原本的密度。
- **開機自動套用**：可選擇每次開機重新套用已確認的密度，適用於開機會重設密度的韌體。
- **免 root**：用 ADB 授權一次即可，也支援 root。
- 直式、橫式自適應版面，支援 12 種語言。

## 需求

- Android 7.0（API 24）以上
- 以下**擇一**：
  - 有 [ADB](https://developer.android.com/tools/adb) 的電腦，只需授權一次（免 root）
  - 已 root 的裝置（可使用 `su`）

## 下載

從 [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) 下載最新的已簽署 APK `screen-density-helper.apk`，或使用[直接下載連結](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk)。在裝置上開啟檔案即可安裝，若出現提示，請允許安裝不明來源的應用程式。也可以在電腦上執行 `adb install screen-density-helper.apk` 安裝。

## 安裝

1. 依[下載](#下載)一節安裝 APK，也可自行建置後執行 `adb install app-debug.apk`。
2. **授權**（已 root 可跳過）：
   1. 在裝置上開啟「設定 → 開發者選項」，啟用「USB 偵錯」，用 USB 連接電腦後在裝置上允許偵錯。若裝置支援[無線偵錯](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)，請讓兩台裝置連上同一個 Wi-Fi，開啟配對視窗後執行 `adb pair <IP>:<配對通訊埠>`。如未自動連線，再用無線偵錯主畫面上的位址和通訊埠執行 `adb connect <IP>:<偵錯通訊埠>`。
   2. 在電腦執行：
      ```
      adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
      ```
   3. 開啟 app，按「重新偵測」，狀態應顯示「✅ ADB 授權」。

   授權在重開機後仍有效。App 無須安裝 Shizuku，也沒有直接整合 Shizuku。只啟動 Shizuku 不會授予這項權限。

## 使用方式

1. 用滑桿、快速選項或直接輸入，選擇密度。
2. 確認最小寬度預覽。
3. 按「套用」，並在 15 秒內按「保留」。
4. 視需要開啟「開機自動套用」。

**範例（UIS7870 2K 車機）**：2000×1200 在原廠密度 240 時為 800 dp；設為 **320** 時為 600 dp，屬於小平板版面。

要全部還原，按「還原原廠」。

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="快速選項與開機自動套用" width="820" />
</p>

## 救援

如果設錯導致畫面無法操作：

- 什麼都不要按，15 秒後會自動還原。
- 或在電腦執行：
  ```
  adb shell wm density reset
  ```

## 已知限制

- 安裝後需先**開啟 app 一次**，系統才會把開機通知傳給它。
- 多數車機熄火時是休眠而非關機，這種情況下發動不會觸發開機套用。不過密度設定本身通常會保留。
- 部分 ROM（如 MIUI）需另外允許「自啟動」，ADB 授權需開啟「USB 偵錯（安全設定）」。
- 只調整主螢幕。
- 部分桌面或 app 在非標準密度下版面可能不太正常。

## 測試紀錄

| 裝置 | Android | 結果 |
|---|---|---|
| UIS7870（7870sc）車機，2000×1200 | 13 | ✅ ADB 授權、套用、自動還原、開機自動套用 |
| 模擬器（手機，1080×2400） | 16（API 36） | ✅ ADB 授權、套用、自動還原、開機自動套用 |

Root 方式與 Android 7–12 尚未測試。

## 運作原理

- **ADB 授權（免 root）**：取得 `WRITE_SECURE_SETTINGS` 後，透過反射呼叫隱藏 API `IWindowManager.setForcedDisplayDensityForUser()`，與 `wm density` 指令使用相同的呼叫。Android 9 以上使用 [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass)。
- **Root**：執行 `su -c "wm density <dpi>"`。
- **開機**：`BroadcastReceiver` 監聽 `BOOT_COMPLETED`、`LOCKED_BOOT_COMPLETED` 及各廠的 `QUICKBOOT_POWERON` 廣播。設定存在 device-protected storage，首次解鎖前也讀得到。

## 建置

```
./gradlew assembleDebug        # APK 位於 app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest    # 單元測試
```

## 發佈版本

先在 GitHub 儲存庫的 **Settings → Secrets and variables → Actions** 依[英文版發佈說明](../README.md#publishing-a-release)設定四個簽署 Secrets。更新 `app/build.gradle.kts` 的 `versionCode` 和 `versionName`，再發佈 GitHub Release。Tag 須指向包含工作流程和版本更新的 commit。GitHub Actions 會建置、簽署並將 `screen-density-helper.apk` 附加到該 Release。後續更新請使用同一把發佈簽署金鑰。

## 授權

[MIT](../LICENSE)
