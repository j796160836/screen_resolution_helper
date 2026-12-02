<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  屏幕密度调整是一款 Android 工具，可调整屏幕密度（DPI），改变界面元素的大小和屏幕可显示的内容量。支持运行 Android 7.0 或更高版本的车机、手机、平板和电视盒。完成一次性 ADB 授权后，即可直接在设备上调整。
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-7.0%2B-17656b" alt="Android 7.0+" />
  <a href="../LICENSE"><img src="https://img.shields.io/badge/license-MIT-16708b" alt="MIT" /></a>
</p>

<p align="center">
  <a href="../README.md">English</a> ·
  <strong>简体中文</strong> ·
  <a href="README.zh-Hant.md">繁體中文</a> ·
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
  <img src="screenshots/density-adjustment.png" alt="密度调节与布局预览" width="820" />
</p>

---

## 功能

滑块每次调整 10 DPI，± 按钮每次调整 1 DPI，点按数值可直接输入。范围按出厂密度计算，并提供快速预设和出厂值。预览显示最小宽度（dp）及手机、小平板或平板布局。支持横竖屏和 12 种语言。

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## 下载

从 [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) 下载最新的已签名 APK `screen-density-helper.apk`，或使用[直接下载链接](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk)。在设备上打开文件即可安装，如有提示，请允许安装未知来源应用。也可以在电脑上执行 `adb install screen-density-helper.apk` 安装。

## 安装与授权

从 GitHub Releases 下载并安装 APK。已 root 的设备可使用 `su`；其他设备只需通过 ADB 授权一次。在「设置 → 开发者选项」开启 USB 调试，连接电脑并允许调试。Android 11 及以上也可开启无线调试，按配对对话框使用 `adb pair`，再用无线调试主页面显示的地址和端口执行 `adb connect`。

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

授权后打开应用，点按「重新检测」，确认显示 ADB 授权。权限重启后仍有效。应用无需 Shizuku，也没有直接集成；仅启动 Shizuku 不会授予此权限。

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## 使用方法

选择密度并查看最小宽度预览。点按「应用」，在 15 秒内点按「保留」，否则自动恢复。可开启开机应用；如需恢复出厂密度，请点按「恢复出厂」。例如 2000×1200 面板在 240 DPI 下为 800 dp，320 DPI 下为 600 dp（小平板布局）。

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="预设与开机应用" width="820" />
</p>

## 恢复

若屏幕无法操作，等待 15 秒自动恢复，或在电脑执行下列命令。

```sh
adb shell wm density reset
```

## 已知限制

安装后先打开应用一次才能接收开机广播。车机熄火时若进入休眠，唤醒不会触发开机应用，但通常会保留密度。MIUI 等固件可能要求允许自启动并启用 USB 调试（安全设置）。仅调整主屏幕，非标准密度可能影响某些桌面或应用的布局。

## 测试记录

已在 Android 13 的 UIS7870（7870sc）车机（2000×1200）和 Android 16（API 36）模拟器（1080×2400）验证 ADB 授权、应用、自动恢复和开机应用。Root 和 Android 7–12 尚未测试。

## 工作原理

ADB 授予 `WRITE_SECURE_SETTINGS` 后，应用通过反射调用隐藏的 `IWindowManager.setForcedDisplayDensityForUser()`；Android 9 及以上使用 [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass)。Root 模式运行 `su -c "wm density <dpi>"`。开机接收器处理 `BOOT_COMPLETED`、`LOCKED_BOOT_COMPLETED` 和厂商的 `QUICKBOOT_POWERON`，并用设备保护存储在首次解锁前读取设置。

## 构建与发布

调试 APK 位于 `app/build/outputs/apk/debug/app-debug.apk`。发布前更新 `versionCode` 和 `versionName`，并按英文说明配置签名密钥。发布 GitHub Release 后，工作流会构建并附上已签名的 `screen-density-helper.apk`。后续更新需使用同一签名密钥。

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## 许可证

[MIT](../LICENSE)
