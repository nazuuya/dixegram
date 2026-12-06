<p align="center">
  <img src="assets/branding/dixegram-icon.svg" width="180" alt="Dixegram app icon">
</p>

<h1 align="center">Dixegram</h1>

<p align="center">
  An independent Android Telegram client fork based on
  <a href="https://github.com/exteraSquad/exteraGram">exteraGram</a>,
  with native Music Theme planned.
</p>

<p align="center">
  <a href="https://github.com/nazuuya/dixegram"><img src="https://img.shields.io/badge/Project-Dixegram-6750A4.svg" alt="Dixegram"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-GPL--3.0-orange.svg" alt="License"></a>
  <a href="ADDITIONAL_TERMS.md"><img src="https://img.shields.io/badge/Upstream-Additional%20Terms-blue.svg" alt="Additional terms"></a>
</p>

[English](#english) · [Русский](#русский)

<a id="english"></a>
## English

**Dixegram** is an independent, open-source Android Telegram client fork based on [exteraGram](https://github.com/exteraSquad/exteraGram), which builds on Telegram for Android. The project keeps the familiar Telegram messaging experience while developing its own identity, interface adjustments and native **Music Theme** feature.

> Dixegram is not an official Telegram or exteraGram release and is not affiliated with or endorsed by either project. It is a modified client with its own name and visual identity.

### What kind of client is Dixegram?

Dixegram is an alternative Android app for using Telegram — not a separate messaging network, bot or standalone music player. It uses the Telegram for Android codebase and the exteraGram fork as its foundation, while this project develops its own interface decisions and built-in features. Your Telegram account and chats remain part of Telegram; Dixegram does not introduce a separate account system or its own messaging servers.

The goal is to preserve familiar Telegram functionality and upstream improvements while adding integrated client-side features. The first major custom feature being developed is Music Theme.

### What is Music Theme?

**Music Theme** is Dixegram's planned dynamic interface-colour system. Instead of applying a fixed accent, it derives a colour palette from the album artwork of the currently playing music and uses that palette to recolour supported parts of the app.

The intended behaviour:

- 🎨 Extract a seed colour from the current track's cover and generate a Material You / Material 3-inspired palette.
- 🔄 Recalculate and apply the palette when the playing track changes.
- ⏸️ Clear the temporary music palette when playback is paused, stopped or the current item is no longer music.
- ↩️ Return to the user's existing app theme after the temporary palette is cleared. The feature should not change the Android system palette or wallpaper.
- 🧩 Keep the user's selected base theme intact; Music Theme is an overlay, not a replacement theme.

The native implementation is being developed inside the client, not as a separate ExteraGram plugin. Palette coverage is still being expanded, and the feature has not yet passed a complete Android build and on-device test.

### Project status

The repository contains the exteraGram source tree and an in-progress Dixegram implementation. The Music Theme controller, cover-colour extraction and temporary theme-colour overlay have been added on the development branch. The build pipeline is being repaired; there is no verified release APK yet.

### Current development goals

- [x] Add the first native Music Theme controller and album-cover palette extraction path.
- [x] Add a temporary theme-colour overlay that does not overwrite the selected base theme.
- [x] Start restoring opaque message bubbles in line with the older 13.1.1 appearance.
- [ ] Finish and validate the Android build.
- [ ] Expand Music Theme coverage across the interface and test track-change / pause / stop behaviour on a device.
- [ ] Add user-facing Music Theme settings and controls.
- [ ] Complete Dixegram branding and prepare a test APK.

Checked items describe code changes present in the development branch; they do not mean that the feature or app has been fully tested or released.

### Upstream

Dixegram is based on [exteraGram](https://github.com/exteraSquad/exteraGram), which itself builds on [Telegram for Android](https://github.com/DrKLO/Telegram). The upstream source and its history are retained through the GitHub fork relationship.

The upstream project includes its own [additional terms](ADDITIONAL_TERMS.md). Modified versions must be clearly distinguished from exteraGram, retain the required attribution notice, and must not use the exteraGram name or logo as the modified app's own identity.

### Building

The upstream build instructions are retained. They describe the exteraGram build system; Dixegram-specific branding and Music Theme work may require additional changes before a distributable Dixegram APK is ready.

#### Requirements

- Android Studio with support for Android Gradle Plugin 9.1, or JDK 17 and the command line
- Android SDK 36 and NDK 29.0.14206865
- Python 3.11 for the full flavor, on PATH as python3.11 or set as python.build in local.properties

#### Steps

1. Clone the repository with its submodules:
   ```bash
   git clone --recursive --shallow-submodules https://github.com/nazuuya/dixegram.git
   ```
   If you cloned without --recursive:
   ```bash
   git submodule update --init --recursive --depth=1
   ```
2. Create a file named API_KEYS in the repository root:
   ```
   APP_ID = 123456
   APP_HASH = "abcdef0123456789abcdef0123456789"
   MAPS_V2_API = your-google-maps-key

   SIGNING_KEY_PASSWORD = key-password
   SIGNING_KEY_ALIAS = key-alias
   SIGNING_KEY_STORE_PASSWORD = keystore-password
   ```
   Get your own APP_ID and APP_HASH at <https://core.telegram.org/api/obtaining_api_id> and a Maps key in the Google Cloud console. Do not ship builds with someone else's keys.
3. Generate a signing key and save the keystore as TMessagesProj/config/exteraGram.jks. Debug builds are signed with it too.
4. Build:
   ```bash
   ./gradlew :TMessagesProj:assembleFullArm64Debug
   ```
   The APK appears in TMessagesProj/build/outputs/apk/. Other variants follow the same pattern: assembleLiteArm64Release, assembleFullAfatRelease, assembleFullBetaDebug.

A full build compiles the plugins SDK from plugins-pysdk/ and downloads a prebuilt plugin analyzer from GitHub; the analyzer is cached in Tools/temp for offline builds.

### Editions

| Flavor | What is inside | ABIs |
|---|---|---|
| full | Everything, including the Python runtime and plugins | armeabi-v7a, arm64-v8a |
| lite | The same client without Python, plugins and method hooking | armeabi-v7a, arm64-v8a, x86, x86_64 |

The second flavor dimension picks the ABI: armv7, arm64, x86, x64, or afat for a universal ARM build. beta is a universal ARM build with beta naming.

### Translations

Telegram's own strings come from the [official translations](https://translations.telegram.org/en/android/). Strings that exist only in exteraGram are translated on [Crowdin](https://crowdin.com/project/exteralocales).

### Thanks

- [exteraGram](https://github.com/exteraSquad/exteraGram) — original upstream base and contributors.
- [Telegram for Android](https://github.com/DrKLO/Telegram)
- [Catogram](https://github.com/Catogram/Catogram)
- [Nekogram](https://gitlab.com/Nekogram/Nekogram)
- [OwlGram](https://github.com/OwlGramDev/OwlGram)

### License

The upstream code is licensed under [GNU GPL v3.0 or later](LICENSE), with [additional terms](ADDITIONAL_TERMS.md) concerning exteraGram attribution and branding. Individual third-party components retain their own licenses and notices. Review those files before redistributing builds.

---

<a id="русский"></a>
## Русский

**Dixegram** — независимый открытый Android-клиент Telegram, форк [exteraGram](https://github.com/exteraSquad/exteraGram), который, в свою очередь, основан на Telegram for Android. Цель проекта — сохранить привычный опыт использования Telegram, развивать собственный визуальный стиль, улучшать интерфейс и встроить **Music Theme** непосредственно в приложение.

> Dixegram не является официальной версией Telegram или exteraGram, не связан с ними и не одобрен их авторами. Это модифицированный клиент с собственным названием и оформлением.

### Что за клиент Dixegram?

Dixegram — альтернативное Android-приложение для использования Telegram, а не отдельная мессенджерная сеть, бот или самостоятельный музыкальный плеер. В его основе лежит код Telegram for Android и форк exteraGram, а сам проект развивает собственные решения для интерфейса и встроенные функции. Аккаунт и переписки остаются частью Telegram: Dixegram не создаёт отдельную систему аккаунтов или собственные серверы для сообщений.

Задача проекта — сохранить привычные возможности Telegram и улучшения upstream-версии, дополняя их интегрированными функциями на стороне клиента. Первая крупная собственная функция в разработке — Music Theme.

### Что такое Music Theme?

**Music Theme** — разрабатываемая система динамической окраски интерфейса Dixegram. Вместо постоянного акцентного цвета она получает основные цвета из обложки воспроизводимой композиции и применяет созданную палитру к поддерживаемым элементам приложения.

Как это должно работать:

- 🎨 Извлекать основной цвет из обложки текущего трека и генерировать палитру в духе Material You / Material 3.
- 🔄 Перестраивать и применять палитру при переключении композиции.
- ⏸️ Убирать временную музыкальную палитру, если воспроизведение приостановлено, остановлено или текущий элемент больше не является музыкой.
- ↩️ Возвращать исходное оформление выбранной пользователем темы после отключения временной палитры. Функция не должна менять системную палитру Android или обои.
- 🧩 Не перезаписывать основную тему пользователя: Music Theme работает как временный слой поверх неё.

Функция разрабатывается непосредственно в исходном коде клиента, а не как отдельный плагин ExteraGram. Поддержка элементов интерфейса ещё расширяется; полная Android-сборка и проверка на устройстве пока не завершены.

### Состояние проекта

В репозитории находится исходный код exteraGram и незавершённая реализация Dixegram. В ветку разработки уже добавлены контроллер Music Theme, извлечение цветов обложки и временный слой цветов темы. Сейчас исправляется система Android-сборки; проверенного APK для релиза пока нет.

### Текущие задачи разработки

- [x] Добавить первую версию нативного контроллера Music Theme и извлечение палитры из обложки.
- [x] Добавить временный слой цветов темы, не перезаписывающий выбранную пользователем тему.
- [x] Начать возвращение непрозрачных пузырей сообщений в соответствии с внешним видом версии 13.1.1.
- [ ] Завершить и проверить Android-сборку.
- [ ] Расширить окраску интерфейса и проверить смену треков, паузу и остановку на устройстве.
- [ ] Добавить пользовательские настройки и переключатели Music Theme.
- [ ] Завершить брендинг Dixegram и подготовить тестовый APK.

Отмеченные пункты означают, что соответствующие изменения добавлены в ветку разработки. Это не означает, что функции полностью протестированы или уже выпущены.

### Кодовая основа

Dixegram основан на [exteraGram](https://github.com/exteraSquad/exteraGram), который, в свою очередь, использует [исходный код Telegram для Android](https://github.com/DrKLO/Telegram). История и связь с upstream-проектом сохраняются через GitHub Fork.

В upstream-проекте есть [дополнительные условия лицензии](ADDITIONAL_TERMS.md). Производные версии должны явно отличаться от exteraGram, сохранять требуемые уведомления об авторстве и не использовать название или логотип exteraGram как собственное имя или значок приложения.

### Сборка

Инструкции ниже сохранены из upstream-проекта. Они описывают исходную систему сборки exteraGram; перед выпуском APK Dixegram могут потребоваться дополнительные изменения брендинга и Music Theme.

#### Требования

- Android Studio с поддержкой Android Gradle Plugin 9.1 либо JDK 17 и инструменты командной строки
- Android SDK 36 и NDK 29.0.14206865
- Python 3.11 для варианта full; Python должен быть доступен как python3.11 или указан через python.build в local.properties

#### Шаги

1. Клонируйте репозиторий вместе с подмодулями:
   ```bash
   git clone --recursive --shallow-submodules https://github.com/nazuuya/dixegram.git
   ```
   Если репозиторий был клонирован без --recursive:
   ```bash
   git submodule update --init --recursive --depth=1
   ```
2. Создайте в корне репозитория файл API_KEYS:
   ```
   APP_ID = 123456
   APP_HASH = "abcdef0123456789abcdef0123456789"
   MAPS_V2_API = ваш_ключ_google_maps

   SIGNING_KEY_PASSWORD = пароль_ключа
   SIGNING_KEY_ALIAS = имя_ключа
   SIGNING_KEY_STORE_PASSWORD = пароль_хранилища
   ```
   Получите собственные APP_ID и APP_HASH на <https://core.telegram.org/api/obtaining_api_id>, а ключ Maps — в Google Cloud Console. Не используйте чужие ключи в своих сборках.
3. Создайте ключ подписи и сохраните хранилище ключей как TMessagesProj/config/exteraGram.jks. Оно используется и для debug-сборок.
4. Запустите сборку:
   ```bash
   ./gradlew :TMessagesProj:assembleFullArm64Debug
   ```
   APK появится в TMessagesProj/build/outputs/apk/. Другие варианты собираются аналогично: assembleLiteArm64Release, assembleFullAfatRelease, assembleFullBetaDebug.

Вариант full собирает SDK плагинов из plugins-pysdk/ и загружает предварительно собранный анализатор плагинов с GitHub. Для офлайн-сборок анализатор кэшируется в Tools/temp.

### Варианты сборки

| Вариант | Состав | ABI |
|---|---|---|
| full | Полная версия, включая Python runtime и плагины | armeabi-v7a, arm64-v8a |
| lite | Клиент без Python, плагинов и перехвата методов | armeabi-v7a, arm64-v8a, x86, x86_64 |

Второе измерение варианта сборки выбирает ABI: armv7, arm64, x86, x64 или afat для универсальной ARM-сборки. beta — универсальная ARM-сборка с beta-названием.

### Переводы

Строки самого Telegram берутся из [официальных переводов](https://translations.telegram.org/en/android/). Строки, добавленные exteraGram, переводятся на [Crowdin](https://crowdin.com/project/exteralocales).

### Благодарности

- [exteraGram](https://github.com/exteraSquad/exteraGram) — исходная кодовая основа и вклад разработчиков.
- [Telegram for Android](https://github.com/DrKLO/Telegram)
- [Catogram](https://github.com/Catogram/Catogram)
- [Nekogram](https://gitlab.com/Nekogram/Nekogram)
- [OwlGram](https://github.com/OwlGramDev/OwlGram)

### Лицензия

Исходный код upstream-проекта распространяется под [GNU GPL v3.0 или более поздней версии](LICENSE) с [дополнительными условиями](ADDITIONAL_TERMS.md), касающимися упоминания exteraGram и использования его бренда. Отдельные сторонние компоненты сохраняют собственные лицензии и уведомления. Перед распространением сборок необходимо проверить эти условия.
