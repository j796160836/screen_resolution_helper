<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Screen Resolution Helper permet d’ajuster la densité d’écran (DPI) sous Android pour modifier la taille des éléments de l’interface et la quantité de contenu affichée. L’application est compatible avec les autoradios, téléphones, tablettes et boîtiers TV sous Android 7.0 ou version ultérieure. Après avoir accordé une fois l’autorisation via ADB, vous pouvez effectuer les réglages directement sur l’appareil.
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
  <strong>Français</strong> ·
  <a href="README.de.md">Deutsch</a> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="Réglage de la densité et aperçu" width="820" />
</p>

---

## Fonctionnalités

Le curseur règle la densité par pas de 10 DPI, les boutons ± par pas de 1 DPI, et un appui sur la valeur permet la saisie directe. La plage dépend de la densité d’usine. Les préréglages incluent les valeurs standard et la valeur d’usine. L’aperçu indique la largeur minimale en dp et la disposition téléphone, petite tablette ou tablette. L’interface s’adapte aux orientations portrait et paysage et prend en charge 12 langues.

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## Téléchargement

Téléchargez le dernier APK signé, `screen-density-helper.apk`, depuis [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) ou via ce [lien direct](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk). Ouvrez le fichier sur l’appareil pour l’installer et, si demandé, autorisez l’installation d’applications de sources inconnues. Vous pouvez aussi l’installer depuis un ordinateur avec `adb install screen-density-helper.apk`.

## Installation et autorisations

Installez l’APK depuis GitHub Releases. Un appareil rooté peut utiliser `su`. Sinon, accordez l’autorisation une fois via ADB. Activez le débogage USB dans Paramètres → Options pour les développeurs, connectez l’appareil à l’ordinateur et autorisez la connexion. Sous Android 11 ou version ultérieure, le débogage sans fil permet d’utiliser `adb pair` avec la boîte de dialogue d’association, puis `adb connect` avec l’adresse et le port affichés sur l’écran principal du débogage sans fil.

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

Ouvrez l’application et relancez la détection pour vérifier l’autorisation ADB. Elle reste valable après un redémarrage. L’application ne nécessite pas Shizuku et ne s’y intègre pas directement. Le démarrage de Shizuku seul n’accorde pas cette autorisation.

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## Utilisation

Choisissez la densité et vérifiez l’aperçu de la largeur minimale. Appliquez le réglage et confirmez-le sous 15 secondes, sinon la densité précédente est rétablie. Vous pouvez activer la réapplication au démarrage ou rétablir la valeur d’usine. Sur un écran de 2000×1200, 240 DPI donnent 800 dp et 320 DPI donnent 600 dp (petite tablette).

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="Préréglages et application au démarrage" width="820" />
</p>

## Récupération

Si l’écran devient inutilisable, attendez la restauration automatique après 15 secondes ou exécutez cette commande sur l’ordinateur.

```sh
adb shell wm density reset
```

## Limites connues

Ouvrez l’application une première fois pour qu’elle reçoive les notifications de démarrage. Si un autoradio se met en veille à la coupure du contact, le réglage n’est pas réappliqué au réveil, mais la densité est généralement conservée. Certaines ROM, comme MIUI, peuvent nécessiter le démarrage automatique et le débogage USB (paramètres de sécurité). Seul l’écran principal est modifié. Une densité non standard peut perturber l’affichage de certains lanceurs et applications.

## Tests

L’autorisation ADB, l’application, la restauration automatique et la réapplication au démarrage ont été vérifiées sur un UIS7870 (7870sc, 2000×1200) sous Android 13 et un émulateur (1080×2400) sous Android 16 (API 36). Le mode root et Android 7 à 12 restent à tester.

## Fonctionnement

Après l’octroi de `WRITE_SECURE_SETTINGS` via ADB, l’application appelle par réflexion l’API masquée `IWindowManager.setForcedDisplayDensityForUser()`. Elle utilise [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass) sous Android 9 ou version ultérieure. Le mode root exécute `su -c "wm density <dpi>"`. Le récepteur traite `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED` et `QUICKBOOT_POWERON` du constructeur. Les réglages sont lus dans le stockage protégé de l’appareil avant le premier déverrouillage.

## Compilation et publication

L’APK de débogage se trouve dans `app/build/outputs/apk/debug/app-debug.apk`. Mettez à jour `versionCode` et `versionName` et configurez les secrets de signature en suivant le guide anglais. La publication d’une version GitHub déclenche l’ajout de `screen-density-helper.apk` signé. Réutilisez la même clé de signature pour les mises à jour.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## Licence

[MIT](../LICENSE)
