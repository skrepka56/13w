<img src="assets/13w-cover.svg" width="100%" alt="13w — музыкальный плеер для Android 7.0 и новее">

<p align="center">
  <strong><a href="https://github.com/skrepka56/13w/actions/runs/52711528369#artifacts">↓ Скачать APK</a></strong>　 · 　<a href="https://github.com/skrepka56/13w/actions/workflows/build.yml">Все сборки</a>　 · 　<a href="https://github.com/skrepka56/13w/issues">Сообщить об ошибке</a>
</p>

<p align="center">
  <a href="docs/assets/img/app-turntable.webp"><img src="docs/assets/img/app-turntable.webp" width="30%" alt="Виниловая пластинка с обложкой альбома"></a>&nbsp; <a href="docs/assets/img/app-player.webp"><img src="docs/assets/img/app-player.webp" width="30%" alt="Плеер с крупной обложкой и управлением воспроизведением"></a>&nbsp; <a href="docs/assets/img/app-flagship.webp"><img src="docs/assets/img/app-flagship.webp" width="30%" alt="Полноэкранный плеер с фоном в цветах альбома"></a>
</p>

<p align="center"><em>Три стиля плеера — винил, классическая обложка и полноэкранный режим.</em></p>

## Музыка и звук

<img align="right" width="19%" src="app/src/main/res/drawable-nodpi/ic_launcher_anime.webp" alt="Маскот 13w в наушниках">

**Слушайте без аккаунта.** Разрешите 13w доступ к музыке на телефоне. Добавляйте любимые треки в избранное и собирайте плейлисты даже без интернета.

**Настройте звук под наушники.** В [аудиолаборатории](docs/assets/img/app-audiolab.webp) можно изменить баланс частот, а в [редакторе переходов](fastlane/metadata/android/en-US/images/phoneScreenshots/6.png) — нарисовать, как одна песня сменяет другую.

**Подключите онлайн-источники.** Установите модуль от разработчика, которому доверяете. От выбранного модуля зависит, где плеер ищет музыку и тексты.

## Установка на Android

1. Войдите в GitHub и откройте [последние сборки 13w](https://github.com/skrepka56/13w/actions/workflows/build.yml). Выберите запуск с зелёной галочкой.
2. Внизу страницы в разделе **Artifacts** нажмите **13w-universal**. Если срок хранения архива истёк, выберите более свежую сборку.
3. Распакуйте ZIP на телефоне и откройте `13w.apk`. Одна сборка подходит для ARM и x86, включая 64-битные устройства.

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
