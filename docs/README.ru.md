<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Screen Resolution Helper — инструмент для настройки плотности экрана (DPI) в Android. Он позволяет менять размер элементов интерфейса и количество информации, помещающейся на экране. Поддерживаются автомагнитолы, телефоны, планшеты и ТВ-приставки с Android 7.0 и новее. Достаточно один раз выдать разрешение через ADB, после чего плотность можно менять прямо на устройстве.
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
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <strong>Русский</strong> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="Настройка плотности и предпросмотр" width="820" />
</p>

---

## Возможности

Ползунок изменяет плотность с шагом 10 DPI, кнопки ± — с шагом 1 DPI. Коснитесь числа, чтобы ввести значение. Диапазон зависит от заводской плотности. Доступны стандартные и заводское значения. Предпросмотр показывает наименьшую ширину в dp и макет телефона, небольшого планшета или планшета. Поддерживаются портретная и альбомная ориентации и 12 языков.

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## Загрузка

Скачайте последний подписанный APK `screen-density-helper.apk` из [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) или по [прямой ссылке](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk). Откройте файл на устройстве, чтобы установить его, и при запросе разрешите установку из неизвестных источников. Также можно установить его с компьютера командой `adb install screen-density-helper.apk`.

## Установка и разрешение

Установите APK из GitHub Releases. На устройстве с root можно использовать `su`. В остальных случаях один раз выдайте разрешение через ADB. Включите отладку по USB в разделе «Настройки → Для разработчиков», подключите устройство к компьютеру и подтвердите подключение. Для беспроводной отладки на Android 11 и новее используйте `adb pair` с диалогом сопряжения, затем `adb connect` с адресом и портом на главном экране беспроводной отладки.

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

Откройте приложение, нажмите «Повторить поиск» и убедитесь, что оно получило разрешение через ADB. Разрешение сохраняется после перезагрузки. Приложению не нужен Shizuku, прямой интеграции нет. Один запуск Shizuku не выдаёт это разрешение.

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## Использование

Выберите плотность и проверьте предпросмотр наименьшей ширины. Примените изменение и нажмите «Оставить» в течение 15 секунд, иначе восстановится прежняя плотность. Можно включить применение при загрузке или восстановить заводское значение. Для экрана 2000×1200 при 240 DPI ширина равна 800 dp, а при 320 DPI — 600 dp (небольшой планшет).

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="Предустановки и применение при загрузке" width="820" />
</p>

## Восстановление

Если экраном невозможно пользоваться, подождите 15 секунд или выполните на компьютере следующую команду.

```sh
adb shell wm density reset
```

## Известные ограничения

После установки один раз откройте приложение, чтобы оно получало уведомление о загрузке. Если автомагнитола засыпает после выключения зажигания, при пробуждении повторное применение не срабатывает, хотя плотность обычно сохраняется. В некоторых прошивках, например MIUI, могут понадобиться автозапуск и отладка по USB (настройки безопасности). Меняется только основной экран. Нестандартная плотность может повлиять на отображение некоторых приложений и лаунчеров.

## Проверенные устройства

Разрешение ADB, применение, автоматический возврат и применение при загрузке проверены на UIS7870 (7870sc, 2000×1200) с Android 13 и эмуляторе (1080×2400) с Android 16 (API 36). Root и Android 7–12 пока не проверены.

## Принцип работы

Получив `WRITE_SECURE_SETTINGS` через ADB, приложение через рефлексию вызывает скрытый API `IWindowManager.setForcedDisplayDensityForUser()`. Начиная с Android 9 используется [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass). В режиме root выполняется `su -c "wm density <dpi>"`. Приёмник обрабатывает `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED` и `QUICKBOOT_POWERON` от производителей и читает настройки из защищённого хранилища устройства до первого разблокирования.

## Сборка и публикация

Отладочный APK находится в `app/build/outputs/apk/debug/app-debug.apk`. Обновите `versionCode` и `versionName` и настройте секреты подписи по английской инструкции. После публикации выпуска в GitHub рабочий процесс прикрепит подписанный `screen-density-helper.apk`. Для обновлений используйте тот же ключ подписи.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## Лицензия

[MIT](../LICENSE)
