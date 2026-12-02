<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Screen Resolution Helper は、Android の画面密度（DPI）を調整し、画面上の要素の大きさや表示できる情報量を変えるツールです。Android 7.0 以降の車載機、スマートフォン、タブレット、TV ボックスに対応します。ADB で一度権限を付与すれば、端末上で直接調整できます。
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-7.0%2B-17656b" alt="Android 7.0+" />
  <a href="../LICENSE"><img src="https://img.shields.io/badge/license-MIT-16708b" alt="MIT" /></a>
</p>

<p align="center">
  <a href="../README.md">English</a> ·
  <a href="README.zh-Hans.md">简体中文</a> ·
  <a href="README.zh-Hant.md">繁體中文</a> ·
  <strong>日本語</strong> ·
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
  <img src="screenshots/density-adjustment.png" alt="密度調整とレイアウトのプレビュー" width="820" />
</p>

---

## 機能

スライダーは 10 DPI 刻み、± ボタンは 1 DPI 刻みで調整できます。数値をタップすると直接入力できます。範囲は出荷時の密度に基づき、標準プリセットと出荷時の値を選べます。dp で最小幅を表示し、スマートフォン、小型タブレット、タブレットのレイアウトを確認できます。縦横表示と 12 言語に対応します。

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## ダウンロード

最新の署名済み APK `screen-density-helper.apk` を [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) または[直接ダウンロードリンク](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk)から入手します。端末でファイルを開いてインストールします。確認が表示されたら提供元不明のアプリのインストールを許可してください。PC から `adb install screen-density-helper.apk` でインストールすることもできます。

## インストールと権限

GitHub Releases から APK をインストールします。root 化済みの端末では `su` を使用できます。それ以外は ADB で一度権限を付与します。「設定 → 開発者向けオプション」で USB デバッグを有効にし、PC に接続して許可します。Android 11 以降のワイヤレスデバッグでは、ペア設定画面で `adb pair` を行い、メイン画面に表示されるアドレスとポートに `adb connect` します。

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

アプリを開いて再検出し、ADB 権限が表示されることを確認します。権限は再起動後も保持されます。Shizuku は不要で、直接連携にも対応していません。Shizuku を起動するだけでは権限は付与されません。

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## 使い方

密度を選び、最小幅のプレビューを確認します。「適用」後 15 秒以内に変更を保持してください。確認しないと前の密度に戻ります。起動時の再適用を有効にしたり、出荷時の値に戻したりできます。2000×1200 の画面では 240 DPI が 800 dp、320 DPI が 600 dp（小型タブレット）です。

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="プリセットと起動時の適用" width="820" />
</p>

## 復旧

操作できない場合は自動復元まで 15 秒待つか、PC で次のコマンドを実行します。

```sh
adb shell wm density reset
```

## 制限事項

起動通知を受け取るにはインストール後に一度アプリを開きます。イグニッションを切るとスリープに入る車載機では復帰時に再適用されませんが、密度は通常維持されます。MIUI などでは自動起動と「USB デバッグ（セキュリティ設定）」が必要な場合があります。対象はメイン画面です。標準外の密度では一部のアプリやランチャーの表示が崩れることがあります。

## 動作確認

Android 13 の UIS7870（7870sc、2000×1200）と Android 16（API 36）のエミュレーター（1080×2400）で、ADB 権限、適用、自動復元、起動時の適用を確認しました。root と Android 7〜12 は未検証です。

## 仕組み

ADB で `WRITE_SECURE_SETTINGS` を付与すると、リフレクションで非公開 API の `IWindowManager.setForcedDisplayDensityForUser()` を呼び出します。Android 9 以降では [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass) を使います。root では `su -c "wm density <dpi>"` を実行します。`BOOT_COMPLETED`、`LOCKED_BOOT_COMPLETED`、メーカー独自の `QUICKBOOT_POWERON` を受信し、初回ロック解除前に端末保護ストレージから設定を読み取ります。

## ビルドとリリース

デバッグ APK は `app/build/outputs/apk/debug/app-debug.apk` に生成されます。`versionCode` と `versionName` を更新し、英語版の手順に従って署名用シークレットを設定します。GitHub Release を公開すると署名済みの `screen-density-helper.apk` が添付されます。更新には同じ署名鍵を使います。

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## ライセンス

[MIT](../LICENSE)
