<p align="center">
  <img src="../app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Screen Resolution Helper" width="112" height="112" />
</p>

<h1 align="center">Screen Resolution Helper</h1>

<p align="center">
  Screen Resolution Helper é uma ferramenta para ajustar a densidade da tela (DPI) no Android e mudar o tamanho dos elementos da interface e a quantidade de conteúdo que cabe na tela. É compatível com centrais multimídia automotivas, celulares, tablets e TV boxes com Android 7.0 ou posterior. Depois de conceder a permissão via ADB uma única vez, você pode fazer os ajustes diretamente no dispositivo.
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
  <strong>Português (Brasil)</strong> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshots/density-adjustment.png" alt="Ajuste de densidade e prévia do layout" width="820" />
</p>

---

## Recursos

O controle deslizante ajusta de 10 em 10 DPI, e os botões ±, de 1 em 1 DPI. Toque no número para digitar um valor. O intervalo depende da densidade de fábrica, e as predefinições incluem os valores padrão e o valor de fábrica. A prévia mostra a menor largura em dp e o layout de celular, tablet pequeno ou tablet. O app se adapta aos modos retrato e paisagem e oferece 12 idiomas.

`120 / 160 / 213 / 240 / 280 / 320 / 360 / 400 / 420 / 480 / 560 / 640`

## Download

Baixe o APK assinado mais recente, `screen-density-helper.apk`, pelo [GitHub Releases](https://github.com/j796160836/screen_resolution_helper/releases/latest) ou por este [link direto](https://github.com/j796160836/screen_resolution_helper/releases/latest/download/screen-density-helper.apk). Abra o arquivo no aparelho para instalar e, se solicitado, permita a instalação de fontes desconhecidas. Você também pode instalar pelo computador com `adb install screen-density-helper.apk`.

## Instalação e permissão

Instale o APK pelo GitHub Releases. Em aparelhos com root, você pode usar `su`. Nos demais, conceda a permissão uma vez com ADB. Ative a depuração USB em Configurações → Opções do desenvolvedor, conecte o aparelho ao computador e autorize a conexão. Para usar a depuração sem fio no Android 11 ou posterior, execute `adb pair` com a caixa de pareamento aberta e depois `adb connect` com o endereço e a porta da tela principal de depuração sem fio.

```sh
adb shell pm grant com.johnny.screen_resolution_helper android.permission.WRITE_SECURE_SETTINGS
```

Abra o app e verifique novamente a permissão para confirmar o acesso via ADB. Ela continua válida após reiniciar. O app dispensa Shizuku e não tem integração direta com ele. Só iniciar o Shizuku não concede a permissão.

[ADB](https://developer.android.com/tools/adb#connect-to-a-device-over-wi-fi)

## Como usar

Escolha a densidade e confira a prévia da menor largura. Aplique e confirme em até 15 segundos. Sem confirmação, o valor anterior volta automaticamente. Você pode reaplicar na inicialização ou restaurar a densidade de fábrica. Em uma tela de 2000×1200, 240 DPI resultam em 800 dp e 320 DPI em 600 dp (tablet pequeno).

<p align="center">
  <img src="screenshots/presets-and-boot.png" alt="Predefinições e aplicação na inicialização" width="820" />
</p>

## Recuperação

Se não conseguir operar a tela, aguarde 15 segundos pela restauração automática ou execute o comando abaixo no computador.

```sh
adb shell wm density reset
```

## Limitações conhecidas

Abra o app uma vez após instalar para receber os avisos de inicialização. Centrais que entram em suspensão ao desligar a ignição não reaplicam o valor ao despertar, mas geralmente mantêm a densidade. Algumas ROMs, como a MIUI, podem exigir inicialização automática e depuração USB (configurações de segurança). Só a tela principal muda. Densidades fora do padrão podem afetar o layout de alguns apps e launchers.

## Testes

A permissão via ADB, a aplicação, a restauração automática e a reaplicação na inicialização foram verificadas em uma UIS7870 (7870sc, 2000×1200) com Android 13 e em um emulador (1080×2400) com Android 16 (API 36). O modo root e o Android 7 a 12 ainda não foram testados.

## Como funciona

Com `WRITE_SECURE_SETTINGS` concedida via ADB, o app chama a API oculta `IWindowManager.setForcedDisplayDensityForUser()` por reflexão. A partir do Android 9, usa [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass). No modo root, executa `su -c "wm density <dpi>"`. O receptor trata `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED` e `QUICKBOOT_POWERON` dos fabricantes e lê as configurações do armazenamento protegido pelo dispositivo antes do primeiro desbloqueio.

## Compilação e publicação

O APK de depuração fica em `app/build/outputs/apk/debug/app-debug.apk`. Atualize `versionCode` e `versionName` e configure os segredos de assinatura conforme o guia em inglês. Ao publicar uma versão no GitHub Releases, o fluxo anexa o `screen-density-helper.apk` assinado. Use a mesma chave de assinatura nas atualizações.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

[GitHub Actions](../README.md#publishing-a-release)

## Licença

[MIT](../LICENSE)
