<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Screen Resolution Helper es una herramienta para ajustar la densidad de pantalla (DPI) en Android y cambiar el tamaño de los elementos de la interfaz y la cantidad de contenido visible. Es compatible con unidades multimedia de coche, teléfonos, tabletas y dispositivos Android TV con Android 7.0 o posterior. Basta con conceder el permiso por ADB una vez para poder hacer los ajustes en el propio dispositivo.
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
  <strong>Español</strong> ·
  <a href="README.fr.md">Français</a> ·
  <a href="README.de.md">Deutsch</a> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="Ajuste de densidad y vista previa" width="820" />
</p>

---

## Funciones

El deslizador ajusta en pasos de 10 DPI, los botones ± en pasos de 1 y el valor se puede escribir al tocarlo. El rango se calcula a partir de la densidad de fábrica. Incluye valores estándar y el valor de fábrica. La vista previa indica el ancho mínimo en dp y el diseño para teléfono, tableta pequeña o tableta. Admite orientación vertical y horizontal y 12 idiomas.

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## Descarga

Descarga el APK firmado más reciente, `screen-density-helper.apk`, desde [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) o con este [enlace directo](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk). Abre el archivo en el dispositivo para instalarlo y, si se solicita, permite instalar apps de origen desconocido. También puedes instalarlo desde un ordenador con `adb install screen-density-helper.apk`.

## Instalación y permisos

Instala el APK de GitHub Releases. En un dispositivo con root puedes usar `su`. En los demás, concede el permiso una vez con ADB. Activa la depuración USB en Ajustes → Opciones para desarrolladores, conecta el dispositivo al ordenador y autoriza la conexión. Para depuración inalámbrica en Android 11 o posterior, usa `adb pair` con el diálogo de vinculación y luego `adb connect` con la dirección y el puerto de la pantalla principal de depuración inalámbrica.

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

Abre la aplicación y vuelve a detectar los permisos para confirmar el acceso por ADB. El permiso se conserva tras reiniciar. La aplicación no requiere Shizuku ni se integra directamente con él. Iniciar Shizuku por sí solo no concede el permiso.

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## Uso

Elige una densidad y revisa el ancho mínimo. Aplica el cambio y confírmalo en 15 segundos para conservarlo. De lo contrario se restaura el valor anterior. Puedes activar la reaplicación al iniciar o restaurar la densidad de fábrica. En un panel de 2000×1200, 240 DPI equivalen a 800 dp y 320 DPI a 600 dp (tableta pequeña).

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="Valores predefinidos y aplicación al iniciar" width="820" />
</p>

## Recuperación

Si no puedes usar la pantalla, espera 15 segundos a que se restaure o ejecuta este comando en el ordenador.

```sh
adb shell wm density reset
```

## Limitaciones conocidas

Abre la aplicación una vez tras instalarla para recibir los avisos de arranque. Al salir de la suspensión, muchas unidades de coche no vuelven a aplicar el ajuste, aunque suelen conservar la densidad. Algunas ROM, como MIUI, pueden requerir el inicio automático y la depuración USB (ajustes de seguridad). Solo cambia la pantalla principal. Algunas aplicaciones y lanzadores pueden verse afectados por densidades no estándar.

## Pruebas

Se verificaron el permiso ADB, la aplicación, la restauración automática y la reaplicación al iniciar en una UIS7870 (7870sc, 2000×1200) con Android 13 y en un emulador (1080×2400) con Android 16 (API 36). El modo root y Android 7–12 aún están pendientes de prueba.

## Funcionamiento

Con `WRITE_SECURE_SETTINGS` concedido por ADB, la aplicación llama por reflexión a la API oculta `IWindowManager.setForcedDisplayDensityForUser()`. En Android 9 o posterior usa [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass). Con root ejecuta `su -c "wm density <dpi>"`. El receptor de arranque procesa `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED` y `QUICKBOOT_POWERON` del fabricante, y lee los ajustes del almacenamiento protegido del dispositivo antes del primer desbloqueo.

## Compilación y publicación

El APK de depuración se genera en `app/build/outputs/apk/debug/app-debug.apk`. Actualiza `versionCode` y `versionName` y configura los secretos de firma según la guía en inglés. Al publicar una versión de GitHub, el flujo adjunta `screen-density-helper.apk` firmado. Usa la misma clave de firma en las actualizaciones.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## Licencia

[MIT](../LICENSE)
