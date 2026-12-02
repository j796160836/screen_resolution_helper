<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Screen Resolution Helper는 Android 화면 밀도(DPI)를 조절해 인터페이스 요소의 크기와 화면에 표시되는 콘텐츠의 양을 바꾸는 도구입니다. Android 7.0 이상의 차량용 헤드 유닛, 휴대전화, 태블릿, TV 박스를 지원합니다. ADB로 권한을 한 번 부여하면 기기에서 직접 조절할 수 있습니다.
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
  <strong>한국어</strong> ·
  <a href="README.es.md">Español</a> ·
  <a href="README.fr.md">Français</a> ·
  <a href="README.de.md">Deutsch</a> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="밀도 조절 및 레이아웃 미리보기" width="820" />
</p>

---

## 기능

슬라이더는 10 DPI, ± 버튼은 1 DPI 단위로 조절합니다. 값을 탭하면 직접 입력할 수 있습니다. 출고 시 밀도에 따라 범위가 정해지며 표준 프리셋과 출고값을 제공합니다. 최소 너비(dp)와 휴대전화, 소형 태블릿 또는 태블릿 레이아웃을 미리 볼 수 있습니다. 가로·세로 화면과 12개 언어를 지원합니다.

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## 다운로드

[GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) 또는 [직접 다운로드 링크](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk)에서 서명된 최신 APK `screen-density-helper.apk`를 받습니다. 기기에서 파일을 열어 설치하고, 안내가 표시되면 출처를 알 수 없는 앱 설치를 허용합니다. 컴퓨터에서 `adb install screen-density-helper.apk`로 설치할 수도 있습니다.

## 설치 및 권한

GitHub Releases에서 APK를 받아 설치합니다. 루팅된 기기는 `su`를 사용할 수 있습니다. 그 외에는 ADB로 권한을 한 번 부여합니다. 설정 → 개발자 옵션에서 USB 디버깅을 켜고 컴퓨터에 연결한 뒤 디버깅을 허용합니다. Android 11 이상에서 무선 디버깅을 쓰려면 페어링 화면에서 `adb pair`를 사용한 뒤 기본 화면에 표시된 주소와 포트로 `adb connect`를 실행합니다.

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

앱을 열고 다시 감지하여 ADB 권한 상태를 확인합니다. 권한은 재부팅 후에도 유지됩니다. Shizuku는 필요하지 않으며 직접 연동되지 않습니다. Shizuku를 시작하는 것만으로는 권한이 부여되지 않습니다.

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## 사용 방법

밀도를 선택하고 최소 너비 미리보기를 확인합니다. 적용한 뒤 15초 이내에 변경을 유지해야 하며, 확인하지 않으면 이전 값으로 돌아갑니다. 부팅 시 재적용을 켜거나 출고값으로 되돌릴 수 있습니다. 2000×1200 화면에서 240 DPI는 800 dp, 320 DPI는 600 dp(소형 태블릿 레이아웃)입니다.

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="프리셋 및 부팅 시 적용" width="820" />
</p>

## 복구

화면을 조작할 수 없으면 15초 동안 기다리거나 컴퓨터에서 다음 명령을 실행합니다.

```sh
adb shell wm density reset
```

## 알려진 제한 사항

부팅 알림을 받으려면 설치 후 앱을 한 번 실행해야 합니다. 시동을 끄면 절전 모드로 들어가는 차량용 기기는 깨어날 때 재적용하지 않지만 보통 밀도는 유지됩니다. MIUI 등에서는 자동 시작과 USB 디버깅(보안 설정)이 필요할 수 있습니다. 기본 화면에만 적용되며 비표준 밀도에서는 일부 앱이나 런처의 레이아웃이 달라질 수 있습니다.

## 테스트 환경

Android 13 UIS7870(7870sc, 2000×1200)과 Android 16(API 36) 에뮬레이터(1080×2400)에서 ADB 권한, 적용, 자동 복원, 부팅 시 적용을 확인했습니다. 루트 방식과 Android 7~12는 아직 테스트하지 않았습니다.

## 작동 원리

ADB로 `WRITE_SECURE_SETTINGS`를 부여하면 리플렉션으로 숨겨진 `IWindowManager.setForcedDisplayDensityForUser()`를 호출합니다. Android 9 이상에서는 [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass)를 사용합니다. 루트 모드는 `su -c "wm density <dpi>"`를 실행합니다. 부팅 수신기는 `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED` 및 제조사의 `QUICKBOOT_POWERON`을 처리하며 첫 잠금 해제 전에 기기 보호 저장소에서 설정을 읽습니다.

## 빌드 및 배포

디버그 APK는 `app/build/outputs/apk/debug/app-debug.apk`에 생성됩니다. `versionCode`와 `versionName`을 갱신하고 영어 안내에 따라 서명용 시크릿을 설정합니다. GitHub Release를 게시하면 서명된 `screen-density-helper.apk`가 첨부됩니다. 후속 업데이트에도 동일한 서명 키를 사용합니다.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## 라이선스

[MIT](../LICENSE)
