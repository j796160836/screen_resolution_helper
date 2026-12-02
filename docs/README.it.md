<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Screen Resolution Helper è uno strumento per regolare la densità dello schermo (DPI) su Android e cambiare le dimensioni degli elementi dell’interfaccia e la quantità di contenuti visibili. Supporta autoradio, telefoni, tablet e TV box con Android 7.0 o successivo. Dopo aver concesso una volta l’autorizzazione via ADB, puoi effettuare le regolazioni direttamente sul dispositivo.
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
  <a href="README.de.md">Deutsch</a> ·
  <strong>Italiano</strong> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="Regolazione della densità e anteprima" width="820" />
</p>

---

## Funzionalità

Il cursore varia la densità di 10 DPI e i pulsanti ± di 1 DPI. Toccando il valore puoi inserirlo direttamente. L’intervallo dipende dalla densità di fabbrica e le preimpostazioni includono i valori standard e quello di fabbrica. L’anteprima mostra la larghezza minima in dp e il layout per telefono, tablet piccolo o tablet. L’app supporta 12 lingue e orientamento verticale e orizzontale.

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## Download

Scarica l’ultimo APK firmato, `screen-density-helper.apk`, da [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) o con questo [link diretto](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk). Apri il file sul dispositivo per installarlo e, se richiesto, consenti l’installazione da origini sconosciute. In alternativa installalo da un computer con `adb install screen-density-helper.apk`.

## Installazione e autorizzazione

Installa l’APK da GitHub Releases. Su un dispositivo con root puoi usare `su`. Negli altri casi concedi l’autorizzazione una volta tramite ADB. Attiva il debug USB in Impostazioni → Opzioni sviluppatore, collega il dispositivo al computer e autorizza la connessione. Per il debug wireless da Android 11, usa `adb pair` con la finestra di associazione, poi `adb connect` con l’indirizzo e la porta mostrati nella schermata principale del debug wireless.

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

Apri l’app e ripeti il rilevamento per verificare l’autorizzazione ADB. L’autorizzazione rimane dopo il riavvio. L’app non richiede Shizuku e non lo integra direttamente. Il solo avvio di Shizuku non concede l’autorizzazione.

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## Utilizzo

Seleziona la densità e controlla l’anteprima della larghezza minima. Applica la modifica e confermala entro 15 secondi, altrimenti viene ripristinata la densità precedente. Puoi riapplicare il valore all’avvio o ripristinare la densità di fabbrica. Su uno schermo da 2000×1200, 240 DPI corrispondono a 800 dp e 320 DPI a 600 dp (tablet piccolo).

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="Preimpostazioni e applicazione all’avvio" width="820" />
</p>

## Ripristino

Se lo schermo diventa inutilizzabile, attendi il ripristino automatico dopo 15 secondi o esegui il comando seguente sul computer.

```sh
adb shell wm density reset
```

## Limitazioni note

Apri l’app una volta dopo l’installazione affinché riceva l’avviso di avvio. Se l’autoradio va in sospensione quando spegni il quadro, al risveglio il valore non viene riapplicato, ma di norma la densità viene conservata. Alcune ROM, come MIUI, possono richiedere l’avvio automatico e il debug USB (impostazioni di sicurezza). La modifica interessa solo lo schermo principale. Densità non standard possono influire `su` alcune app e launcher.

## Dispositivi testati

Autorizzazione ADB, applicazione, ripristino automatico e riapplicazione all’avvio sono stati verificati `su` UIS7870 (7870sc, 2000×1200) con Android 13 e `su` un emulatore (1080×2400) con Android 16 (API 36). Root e Android 7–12 non sono ancora stati testati.

## Funzionamento

Dopo aver ottenuto `WRITE_SECURE_SETTINGS` via ADB, l’app richiama tramite reflection l’API nascosta `IWindowManager.setForcedDisplayDensityForUser()`. Da Android 9 usa [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass). La modalità root esegue `su -c "wm density <dpi>"`. Il ricevitore gestisce `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED` e `QUICKBOOT_POWERON` del produttore e legge le impostazioni dall’archiviazione protetta del dispositivo prima del primo sblocco.

## Compilazione e pubblicazione

L’APK di debug si trova in `app/build/outputs/apk/debug/app-debug.apk`. Aggiorna `versionCode` e `versionName` e configura i segreti per la firma seguendo la guida in inglese. Quando pubblichi una release `su` GitHub, il workflow allega `screen-density-helper.apk` firmato. Usa la stessa chiave di firma per gli aggiornamenti.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## Licenza

[MIT](../LICENSE)
