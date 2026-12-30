<img src="assets/13w-cover.svg" width="100%" alt="13w — музыкальный плеер для Android 7.0 и новее">

<p align="center">
  <strong><a href="https://github.com/skrepka56/13w/releases/download/13w-10-beta/13w.apk">↓ Скачать APK</a></strong>　 · 　<a href="https://github.com/skrepka56/13w/actions/workflows/build.yml">Все сборки</a>　 · 　<a href="https://github.com/skrepka56/13w/issues">Сообщить об ошибке</a>
</p>

<p align="center">
  <a href="assets/screenshots/welcome.png"><img src="assets/screenshots/welcome.png" width="31%" alt="Приветствие 13w на Android 14"></a>&nbsp; <a href="assets/screenshots/library.png"><img src="assets/screenshots/library.png" width="31%" alt="Библиотека 13w с локальным треком"></a>&nbsp; <a href="assets/screenshots/playing.png"><img src="assets/screenshots/playing.png" width="31%" alt="Мини-плеер 13w во время воспроизведения"></a>
</p>

<p align="center"><em>Первый запуск · Библиотека · Мини-плеер с демотреком «Ночная орбита»</em></p>

## Музыка и звук

<img align="right" width="19%" src="app/src/main/res/drawable-nodpi/ic_launcher_anime.webp" alt="Маскот 13w в наушниках">

**Слушайте без аккаунта.** Разрешите 13w доступ к музыке на телефоне. Добавляйте любимые треки в избранное и собирайте плейлисты даже без интернета.

**Настройте звук под наушники.** В аудиолаборатории можно изменить баланс частот, а в редакторе переходов — нарисовать, как одна песня сменяет другую.

**Подключите онлайн-источники.** Установите модуль от разработчика, которому доверяете. От выбранного модуля зависит, где плеер ищет музыку и тексты.

## Установка на Android

1. [Скачайте 13w.apk](https://github.com/skrepka56/13w/releases/download/13w-10-beta/13w.apk) на телефон. Вход в GitHub не требуется.
2. Откройте APK и подтвердите установку. Если Android запросит разрешение, дайте его только приложению, из которого открыли файл.
3. Запустите 13w и разрешите доступ к музыке на устройстве.

> **Перед обновлением** сохраните резервную копию библиотеки и настроек. Подписи тестовых APK могут отличаться. В этом случае Android не позволит установить новую версию поверх старой.

<details>
<summary><strong>Сборка из исходников</strong></summary>

Понадобятся JDK 21, Android SDK 37, NDK 27.0.12077973 и CMake 3.22.1. Укажите путь к SDK в `local.properties` или через `ANDROID_HOME`.

```sh
./gradlew assembleUniversalFossDebug --no-configuration-cache
```

В Windows используйте `gradlew.bat`. Результат появится в `app/build/outputs/apk/universalFoss/debug/`. Настройки сборки доступны в [конфигурации Android](app/build.gradle.kts) и [сценарии GitHub Actions](.github/workflows/build.yml).

</details>

## О проекте

<img align="right" width="64" src="assets/icon.png" alt="Значок 13w">

13w основан на [Mochy Music](https://github.com/realidkroo/Mochy-Music) от realidkroo и участников проекта. В версии от 30 декабря 2026 года обновлены оформление, экраны приветствия и профиль. Проект распространяется под лицензией [GNU GPL v3](LICENSE).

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
