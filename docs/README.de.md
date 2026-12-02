<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Mit Screen Resolution Helper kannst du unter Android die Bildschirmdichte (DPI) einstellen und damit die Größe der Bedienelemente und die Menge der sichtbaren Inhalte ändern. Die App unterstützt Autoradios, Smartphones, Tablets und TV-Boxen ab Android 7.0. Nach einmaliger Freigabe per ADB kannst du die Einstellung direkt am Gerät ändern.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-7.0%2B-17656b" alt="Android 7.0+" />
  <a href="../LICENSE"><img src="https://img.shields.io/badge/license-MIT-16708b" alt="MIT" /></a>
</p>

<p align="center">
  <a href="../README.md">English</a> ·
  <a href="README.zh-Hans.md">简体中文</a> ·
  <a href="README.zh-Hant.md">繁體中文</a> ·
  <a href="README.ja.md">日本語</a> ·
  <a href="README.ko.md">한국어</a> ·
  <a href="README.es.md">Español</a> ·
  <a href="README.fr.md">Français</a> ·
  <strong>Deutsch</strong> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="Dichteeinstellung und Layoutvorschau" width="820" />
</p>

---

## Funktionen

Der Regler arbeitet in 10-DPI-Schritten, die ±-Tasten in 1-DPI-Schritten. Durch Antippen lässt sich der Wert direkt eingeben. Der Bereich richtet sich nach der Werksdichte. Standardwerte und der Werkswert sind als Voreinstellungen verfügbar. Die Vorschau zeigt die kleinste Breite in dp und das Layout für Telefon, kleines Tablet oder Tablet. Die App unterstützt Hoch- und Querformat sowie 12 Sprachen.

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## Download

Lade die neueste signierte APK `screen-density-helper.apk` aus [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) oder über diesen [Direktlink](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk) herunter. Öffne die Datei auf dem Gerät, um sie zu installieren, und erlaube bei Nachfrage die Installation aus unbekannten Quellen. Alternativ installierst du sie vom Computer mit `adb install screen-density-helper.apk`.

## Installation und Berechtigung

Installiere die APK aus GitHub Releases. Auf gerooteten Geräten kannst du `su` verwenden. Andernfalls erteilst du die Berechtigung einmal über ADB. Aktiviere in Einstellungen → Entwickleroptionen das USB-Debugging, verbinde das Gerät mit dem Computer und bestätige die Verbindung. Für kabelloses Debugging ab Android 11 verwende `adb pair` mit dem Kopplungsdialog und anschließend `adb connect` mit Adresse und Port aus dem Hauptbildschirm für kabelloses Debugging.

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

Öffne die App und prüfe die Berechtigung erneut. Sie bleibt nach einem Neustart erhalten. Shizuku ist nicht erforderlich und nicht direkt integriert. Allein durch das Starten von Shizuku wird keine Berechtigung erteilt.

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## Bedienung

Wähle eine Dichte und prüfe die Vorschau der kleinsten Breite. Wende den Wert an und bestätige ihn innerhalb von 15 Sekunden. Andernfalls wird die vorherige Dichte wiederhergestellt. Du kannst den Wert beim Start erneut anwenden lassen oder die Werksdichte wiederherstellen. Bei 2000×1200 ergeben 240 DPI 800 dp und 320 DPI 600 dp (Layout für kleine Tablets).

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="Voreinstellungen und Anwenden beim Start" width="820" />
</p>

## Wiederherstellung

Wenn der Bildschirm unbedienbar ist, warte 15 Sekunden auf die automatische Wiederherstellung oder führe diesen Befehl am Computer aus.

```sh
adb shell wm density reset
```

## Bekannte Einschränkungen

Öffne die App nach der Installation einmal, damit sie Startbenachrichtigungen erhält. Wechseln Autoradios beim Ausschalten der Zündung in den Standby, wird der Wert beim Aufwachen nicht erneut angewendet, bleibt aber normalerweise erhalten. Manche ROMs wie MIUI erfordern Autostart und USB-Debugging (Sicherheitseinstellungen). Die Änderung betrifft nur das Hauptdisplay. Ungewohnte Dichten können die Darstellung mancher Apps und Launcher beeinträchtigen.

## Getestet auf

ADB-Berechtigung, Anwenden, automatische Wiederherstellung und Anwenden beim Start wurden auf einem UIS7870 (7870sc, 2000×1200) mit Android 13 und einem Emulator (1080×2400) mit Android 16 (API 36) getestet. Root und Android 7–12 sind bisher ungetestet.

## Funktionsweise

Nach der ADB-Freigabe von `WRITE_SECURE_SETTINGS` ruft die App die versteckte API `IWindowManager.setForcedDisplayDensityForUser()` mittels Reflection auf. Ab Android 9 verwendet sie [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass). Der Root-Modus führt `su -c "wm density <dpi>"` aus. Der Startempfänger verarbeitet `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED` und `QUICKBOOT_POWERON` des Herstellers und liest die Einstellungen vor dem ersten Entsperren aus dem gerätegeschützten Speicher.

## Build und Veröffentlichung

Die Debug-APK liegt unter `app/build/outputs/apk/debug/app-debug.apk`. Aktualisiere `versionCode` und `versionName` und richte die Signatur-Secrets nach der englischen Anleitung ein. Nach Veröffentlichung eines GitHub Releases hängt der Workflow `screen-density-helper.apk` signiert an. Verwende für Updates denselben Signaturschlüssel.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## Lizenz

[MIT](../LICENSE)
