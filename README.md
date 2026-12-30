<p align="center">
  <img src="app/src/main/res/drawable-nodpi/module_store_welcome.webp" width="100%" alt="Маскот 13w с коробкой модулей на фоне звуковых волн">
</p>

<h1 align="center">13w</h1>
<p align="center"><strong>Музыкальный плеер для Android</strong><br>
Слушайте музыку с телефона без аккаунта, меняйте оформление плеера и настраивайте переходы между треками.</p>

<p align="center">
  <a href="https://github.com/skrepka56/13w/actions/workflows/build.yml"><img alt="Сборки APK" src="https://img.shields.io/badge/Сборки_APK-7655D9?style=for-the-badge&logo=android&logoColor=white"></a>
  <img alt="Android 7.0 и новее" src="https://img.shields.io/badge/Android-7.0%2B-70E3C0?style=for-the-badge&labelColor=202338">
  <a href="LICENSE"><img alt="Лицензия GPL v3" src="https://img.shields.io/badge/License-GPL_v3-92B7FF?style=for-the-badge&labelColor=202338"></a>
</p>

## Внутри плеера

<p align="center">
  <a href="fastlane/metadata/android/en-US/images/phoneScreenshots/11.png"><img src="fastlane/metadata/android/en-US/images/phoneScreenshots/11.png" alt="Выбор стиля плеера" width="24%"></a>
  <a href="fastlane/metadata/android/en-US/images/phoneScreenshots/7.png"><img src="fastlane/metadata/android/en-US/images/phoneScreenshots/7.png" alt="Избранные треки" width="24%"></a>
  <a href="fastlane/metadata/android/en-US/images/phoneScreenshots/9.png"><img src="fastlane/metadata/android/en-US/images/phoneScreenshots/9.png" alt="Аудиолаборатория" width="24%"></a>
  <a href="fastlane/metadata/android/en-US/images/phoneScreenshots/6.png"><img src="fastlane/metadata/android/en-US/images/phoneScreenshots/6.png" alt="Редактор переходов" width="24%"></a>
</p>

- **Оформление.** Выберите стиль экрана воспроизведения и посмотрите, как он выглядит с обложкой текущего трека.
- **Библиотека.** Отмечайте любимые песни сердечком и собирайте их в плейлисты.
- **Аудиолаборатория.** Настройте эквалайзер под свои наушники и добавьте звуковые эффекты.
- **Переходы.** Задайте на графике, как затихает один трек и набирает громкость следующий.

## Установка

<img align="right" width="18%" src="app/src/main/res/drawable-nodpi/ic_launcher_anime.webp" alt="Маскот 13w в наушниках">

1. Войдите в GitHub и откройте [сборки 13w Android](https://github.com/skrepka56/13w/actions/workflows/build.yml).
2. Выберите запуск с зелёной галочкой. В разделе **Artifacts** скачайте **13w-universal**.
3. Распакуйте ZIP, установите `13w.apk` и разрешите доступ к музыке на устройстве.

Для локальной музыки этого достаточно. Чтобы добавить онлайн-источник, откройте **Модули** и установите совместимый пакет от разработчика, которому доверяете.

> [!IMPORTANT]
> В Actions доступны тестовые сборки. Перед обновлением сохраните резервную копию библиотеки и настроек. Если подпись APK изменилась, Android не позволит установить его поверх старой версии.

<details>
<summary><strong>Сборка из исходников</strong></summary>

Понадобятся JDK 21, Android SDK 37, NDK 27.0.12077973 и CMake 3.22.1. Укажите путь к SDK в `local.properties` или через `ANDROID_HOME`.

```sh
./gradlew assembleUniversalFossDebug --no-configuration-cache
```

В Windows используйте `gradlew.bat`. Результат появится в `app/build/outputs/apk/universalFoss/debug/`. Настройки сборки доступны в [конфигурации Android](app/build.gradle.kts) и [сценарии GitHub Actions](.github/workflows/build.yml).

</details>

<img align="right" width="72" src="assets/icon.png" alt="Логотип 13w">

## О проекте

13w основан на [Mochy Music](https://github.com/realidkroo/Mochy-Music) от realidkroo и участников проекта. В этой версии изменены оформление, экраны приветствия и профиль. Лицензия — [GNU GPL v3](LICENSE). Изменения от 30 декабря 2026 года.

<details>
<summary>Проекты, библиотеки и авторы</summary>

| Проект | Авторы | Вклад |
| --- | --- | --- |
| [Vivi-music](https://github.com/vivizzz007/vivi-music) | [vivizzz007Z](https://github.com/vivizzz007Z) | Основа приложения |
| [Metrolist](https://github.com/MetrolistGroup/Metrolist) | [MetrolistGroup](https://github.com/MetrolistGroup) | Базовая архитектура |
| [ArchiveTune](https://github.com/rukamori/ArchiveTune) | [Rukamori](https://github.com/rukamori) | Дизайн |
| [Monochrome](https://github.com/monochrome-music/monochrome) ([website](https://monochrome.st)) | [monochrome-music](https://github.com/monochrome-music) | Потоки FLAC |
| [AutoEq](https://autoeq.app) |  | Профили эквалайзера |
| [InnerTubeX](https://github.com/MetrolistGroup/innertubex) | [MetrolistGroup](https://github.com/MetrolistGroup) | Работа с потоками YouTube |
| [Kurl](https://github.com/johnshields/kurl) | [John Shields](https://github.com/johnshields) | Обработка ссылок при отправке в другие приложения |
| [Redomi](https://github.com/acszo/Redomi) | [acszo](https://github.com/acszo) | Поиск треков в разных сервисах |

### Источники текстов песен

| Проект | Авторы | Вклад |
| --- | --- | --- |
| [SimpMusic](https://github.com/maxrave-dev/SimpMusic) | [maxrave-dev](https://github.com/maxrave-dev) |
| [LRCLib](https://github.com/tranxuanthang/lrclib) ([website](https://lrclib.net/)) | [tranxuanthang](https://github.com/tranxuanthang) |
| [lrc.red](https://lrc.red) |  | Тексты с синхронизацией по словам |
| [LyricsPlus](https://github.com/ibratabian17/LyricsPlus) | [Ibra Al Tabian](https://github.com/ibratabian17) |
| [Better Lyrics API](https://github.com/better-lyrics/api) | [Boidushya](https://github.com/boidushya) |
| [Unison Lyrics](https://github.com/better-lyrics/unison) | [Boidushya](https://github.com/boidushya) |

</details>
