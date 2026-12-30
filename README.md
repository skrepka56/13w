<img src="assets/icon.png" width="96" alt="Логотип 13w">

# 13w

Музыкальный плеер для Android 7.0 и новее. Слушайте музыку с телефона, собирайте плейлисты и настраивайте звучание в аудиолаборатории. Для прослушивания локальных файлов аккаунт не нужен.

## Первый запуск

1. Установите `13w.apk` и откройте плеер.
2. Разрешите доступ к музыке на устройстве, чтобы треки появились в библиотеке.
3. Для онлайн-источников откройте раздел модулей и добавьте совместимый пакет от разработчика, которому доверяете. Доступность поиска, текстов и потокового воспроизведения зависит от источника.

## Где взять APK

Во вкладке **Actions** откройте **13w Android** и выберите успешную сборку. В разделе **Artifacts** скачайте `13w-universal` и распакуйте архив. Внутри находится APK для ARM и x86, включая 64-битные устройства.

**Перед обновлением** сохраните резервную копию библиотеки и настроек. Тестовые сборки могут иметь разные подписи. Если Android отклоняет обновление, проверьте резервную копию до удаления предыдущей версии.

## Сборка из исходников

Понадобятся JDK 21, Android SDK 37, NDK 27.0.12077973 и CMake 3.22.1. Укажите путь к SDK в `local.properties` или через `ANDROID_HOME`.

```sh
./gradlew assembleUniversalFossDebug --no-configuration-cache
```

В Windows используйте `gradlew.bat`. Результат появится в `app/build/outputs/apk/universalFoss/debug/`. Настройки сборки доступны в [конфигурации Android](app/build.gradle.kts) и [сценарии GitHub Actions](.github/workflows/build.yml).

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
