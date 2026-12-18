# RotP: The World (OVA)

Аддон для **Ripples of the Past**, добавляющий The World из OVA по JoJo's Bizarre Adventure 1993 года.

## Требования

| Компонент | Версия |
| --- | --- |
| Minecraft | 1.16.5 |
| Minecraft Forge | 36.2.34 или совместимая версия 36.x |
| Ripples of the Past | 0.2.2 или новее |
| Java для сборки | JDK 8 |

## Установка

Скачайте JAR из [релизов](https://github.com/Pucan4c/RotP-The-World-OVA/releases) и поместите его в папку `mods` вместе с Ripples of the Past. Запустите Minecraft 1.16.5 с Forge.

## Подготовка проекта

Клонируйте репозиторий, установите JDK 8 и откройте проект как Gradle-проект в IntelliJ IDEA или Eclipse. Укажите JDK 8 для Gradle в настройках IDE. При первом запуске Gradle скачает необходимые зависимости; для этого нужен интернет.

На Windows можно запустить `build.bat`. Если JDK 8 отсутствует в `JAVA_HOME` и папке `.jdk8`, скрипт скачает её в `.jdk8` внутри проекта.

## Сборка и запуск для разработки

В корне проекта выполните:

| Действие | Windows | Linux / macOS |
| --- | --- | --- |
| Собрать JAR | `gradlew.bat build --no-daemon` | `./gradlew build --no-daemon` |
| Запустить клиент для разработки | `gradlew.bat runClient` | `./gradlew runClient` |
| Запустить сервер для разработки | `gradlew.bat runServer` | `./gradlew runServer` |
| Запустить генерацию ресурсов | `gradlew.bat runData` | `./gradlew runData` |

Готовый JAR находится в `build/libs/`. Игровые файлы среды разработки создаются в папке `run/`; сгенерированные ресурсы — в `src/generated/resources/`.

Сборка JAR проверена в GitHub Actions. Запуски клиента и сервера пока не проверены; проверка `runData` завершилась с ошибкой, причина выясняется.

## Структура

- `src/main/java/` — исходный код аддона.
- `src/main/resources/` — ресурсы и метаданные мода.
- `gradle/`, `gradlew`, `gradlew.bat` — Gradle Wrapper для сборки проекта.
- `build.gradle`, `gradle.properties` — настройки сборки и версии зависимостей.
- `build.bat`, `build.ps1` — дополнительные скрипты сборки для Windows.

Структура и настройки разработки ориентированы на [RotP Addon Example](https://github.com/StandoByte/RotP-Addon-example).
