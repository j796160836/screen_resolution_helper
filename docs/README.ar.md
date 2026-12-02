<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  يتيح لك تطبيق Screen Resolution Helper ضبط كثافة الشاشة (DPI) على أندرويد لتغيير حجم عناصر الواجهة وكمية المحتوى المعروض. يدعم وحدات الوسائط في السيارات والهواتف والأجهزة اللوحية وأجهزة التلفاز التي تعمل بنظام Android 7.0 أو أحدث. بعد منح الإذن عبر ADB مرة واحدة، يمكنك ضبط الكثافة على الجهاز مباشرةً.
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
  <a href="README.ru.md">Русский</a> ·
  <strong>العربية</strong>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="ضبط الكثافة ومعاينة التخطيط" width="820" />
</p>

---

## الميزات

يغيّر شريط التمرير الكثافة بمقدار 10 DPI، ويغيّرها الزران ± بمقدار 1 DPI. اضغط على القيمة لإدخالها مباشرةً. يُحسب النطاق بناءً على كثافة المصنع، وتتوفر قيم قياسية مسبقة وقيمة المصنع. تُظهر المعاينة أصغر عرض بوحدة dp وتخطيط الهاتف أو الجهاز اللوحي الصغير أو الجهاز اللوحي. يدعم التطبيق العرض العمودي والأفقي و12 لغة.

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## التنزيل

نزّل أحدث ملف APK موقّع `screen-density-helper.apk` من [إصدارات GitHub](https://github.com/j796160836/screen_resolution_helper/releases/latest) أو عبر [الرابط المباشر](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk). افتح الملف على الجهاز لتثبيته، واسمح بتثبيت التطبيقات من مصادر غير معروفة إذا طُلب منك ذلك. ويمكنك أيضًا تثبيته من الكمبيوتر باستخدام `adb install screen-density-helper.apk`.

## التثبيت ومنح الإذن

ثبّت ملف APK من إصدارات GitHub. يمكنك استخدام `su` على جهاز بصلاحية الجذر. وللأجهزة الأخرى، امنح الإذن مرة واحدة باستخدام ADB. فعّل تصحيح أخطاء USB من الإعدادات ← خيارات المطوّر، وصِل الجهاز بالكمبيوتر واسمح بالاتصال. للتصحيح اللاسلكي في Android 11 أو أحدث، استخدم `adb pair` مع نافذة الاقتران، ثم `adb connect` مع العنوان والمنفذ الظاهرين في الشاشة الرئيسية للتصحيح اللاسلكي.

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

افتح التطبيق وأعد اكتشاف الإذن للتأكد من منحه عبر ADB. يبقى الإذن بعد إعادة التشغيل. لا يتطلب التطبيق Shizuku ولا يتكامل معه مباشرةً. تشغيل Shizuku وحده لا يمنح هذا الإذن.

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## الاستخدام

اختر الكثافة وراجع معاينة أصغر عرض. طبّق التغيير وأكّده خلال 15 ثانية، وإلا تُستعاد الكثافة السابقة. يمكنك تفعيل إعادة التطبيق عند بدء التشغيل أو استعادة قيمة المصنع. على شاشة 2000×1200، تعطي كثافة 240 DPI عرضًا قدره 800 dp، وتعطي 320 DPI عرضًا قدره 600 dp (تخطيط جهاز لوحي صغير).

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="الإعدادات المسبقة والتطبيق عند بدء التشغيل" width="820" />
</p>

## الاستعادة

إذا تعذّر استخدام الشاشة، انتظر 15 ثانية لتتم الاستعادة تلقائيًا أو نفّذ الأمر التالي على الكمبيوتر.

```sh
adb shell wm density reset
```

## القيود المعروفة

افتح التطبيق مرة بعد التثبيت حتى يتلقى إشعار بدء التشغيل. عند استيقاظ وحدة السيارة من وضع السكون بعد إطفاء المحرك، لا يُعاد تطبيق الإعداد، لكن الكثافة تبقى عادةً. قد تتطلب بعض البرامج الثابتة، مثل MIUI، تفعيل التشغيل التلقائي وتصحيح أخطاء USB (إعدادات الأمان). يتغير إعداد الشاشة الرئيسية فقط، وقد تؤثر الكثافة غير القياسية في تخطيط بعض التطبيقات أو واجهات الشاشة الرئيسية.

## الأجهزة المختبرة

تم التحقق من إذن ADB وتطبيق الكثافة والاستعادة التلقائية وإعادة التطبيق عند بدء التشغيل على وحدة UIS7870 ‏(7870sc، ‏2000×1200) بنظام Android 13 ومحاكي ‏(1080×2400) بنظام Android 16 ‏(API 36). لم يُختبر وضع الجذر ولا إصدارات Android من 7 إلى 12 بعد.

## آلية العمل

بعد منح `WRITE_SECURE_SETTINGS` عبر ADB، يستدعي التطبيق واجهة `IWindowManager.setForcedDisplayDensityForUser()` المخفية باستخدام الانعكاس البرمجي. ويستخدم [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass) بدءًا من Android 9. ينفّذ وضع الجذر `su -c "wm density <dpi>"`. يعالج مستقبِل بدء التشغيل `BOOT_COMPLETED` وLOCKED_BOOT_COMPLETED وQUICKBOOT_POWERON الخاص بالشركة المصنّعة، ويقرأ الإعدادات من مساحة تخزين محمية بالجهاز قبل فتح القفل لأول مرة.

## البناء والنشر

يوجد ملف APK لتصحيح الأخطاء في `app/build/outputs/apk/debug/app-debug.apk`. حدّث `versionCode` وversionName وأعدّ أسرار التوقيع وفق الدليل الإنجليزي. عند نشر إصدار على GitHub، يرفق سير العمل الملف الموقّع `screen-density-helper.apk`. استخدم مفتاح التوقيع نفسه للتحديثات.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## الترخيص

[MIT](../LICENSE)
