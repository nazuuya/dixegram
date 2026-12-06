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

**Русский:** Dixegram — независимый форк exteraGram для Android. В планах — встроенная функция Music Theme, которая будет менять палитру интерфейса по обложке текущего трека.

> Dixegram is not an official Telegram or exteraGram release and is not affiliated with or endorsed by either project. This is a modified version and is intentionally presented under a different name and icon.

## Project status

The full exteraGram source tree is now present in this repository as the starting codebase. The current upstream base is the exteraGram main branch at the time this fork was created. Dixegram-specific application changes, Music Theme, package identity changes, and a verified APK build are still pending.

## Dixegram roadmap

- [ ] Replace the launcher icon with the Dixegram glass emblem across all app icon variants.
- [ ] Rebrand app name and user-visible exteraGram identity to Dixegram where appropriate.
- [ ] Implement native Music Theme using album-art-derived Material You / Material 3 colors.
- [ ] Update the palette when the playing track changes.
- [ ] Restore the exact user-selected theme when playback stops or Music Theme is disabled.
- [ ] Preserve upstream credits, notices, and third-party licenses.

These are planned tasks, not claims about completed functionality.

## Upstream

Dixegram is based on [exteraGram](https://github.com/exteraSquad/exteraGram), which itself builds on [Telegram for Android](https://github.com/DrKLO/Telegram). The upstream source and its history are retained through the GitHub fork relationship.

The upstream project includes its own [additional terms](ADDITIONAL_TERMS.md). In particular, modified versions must be clearly distinguished from exteraGram, retain the required attribution notice, and must not use the exteraGram name or logo as the modified app's own identity.

## Building

The upstream build instructions below are retained. They describe the exteraGram build system; Dixegram-specific branding and Music Theme work may require additional changes before a distributable Dixegram APK is ready.

### Requirements

- Android Studio with support for Android Gradle Plugin 9.1, or JDK 17 and the command line
- Android SDK 36 and NDK 29.0.14206865
- Python 3.11 for the full flavor, on PATH as python3.11 or set as python.build in local.properties

### Steps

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

## Editions

| Flavor | What is inside | ABIs |
|---|---|---|
| full | Everything, including the Python runtime and plugins | armeabi-v7a, arm64-v8a |
| lite | The same client without Python, plugins and method hooking | armeabi-v7a, arm64-v8a, x86, x86_64 |

The second flavor dimension picks the ABI: armv7, arm64, x86, x64, or afat for a universal ARM build. beta is a universal ARM build with beta naming.

## Translations

Telegram's own strings come from the [official translations](https://translations.telegram.org/en/android/). Strings that exist only in exteraGram are translated on [Crowdin](https://crowdin.com/project/exteralocales).

## Thanks

- [exteraGram](https://github.com/exteraSquad/exteraGram) — original upstream base and contributors.
- [Telegram for Android](https://github.com/DrKLO/Telegram)
- [Catogram](https://github.com/Catogram/Catogram)
- [Nekogram](https://gitlab.com/Nekogram/Nekogram)
- [OwlGram](https://github.com/OwlGramDev/OwlGram)

## License

The upstream code is licensed under [GNU GPL v3.0 or later](LICENSE), with [additional terms](ADDITIONAL_TERMS.md) concerning exteraGram attribution and branding. Individual third-party components retain their own licenses and notices. Review those files before redistributing builds.
