# RotP: The World (OVA)

Аддон для мода **Ripples of the Past** (JoJo's Bizarre Adventure) для **Minecraft 1.16.5 / Forge**.

Добавляет стенд **The World (OVA)** из OVA 1993 года: удары, барараж, тяжёлые атаки, остановку времени и «DIE».

## Требования

| Компонент | Версия |
|---|---|
| Minecraft | 1.16.5 |
| Forge | 36.x (собирается на 36.2.34) |
| Ripples of the Past (`jojo`) | 0.2.2+ |

## Как собрать jar

Сборка требует **JDK 8** (не 17/21/25 — ForgeGradle для 1.16.5 с ними не работает).

### Вариант 1 — просто запустить скрипт (Windows)

Дважды кликни `build.bat` (или запусти `build.ps1` в PowerShell). Скрипт сам найдёт Java 8,
а если её нет — скачает Temurin JDK 8 в папку `.jdk8` и соберёт мод.

Готовый jar появится в `build/libs/`.

> Первая сборка долгая: Gradle скачает Minecraft, Forge и Ripples of the Past (несколько сотен МБ).
> Дальше сборки идут быстро, всё кэшируется.

### Вариант 2 — вручную

```bat
gradlew.bat build
```

Перед этим убедись, что `JAVA_HOME` указывает на JDK 8.

### Вариант 3 — GitHub Actions

В репозитории есть workflow `.github/workflows/build.yml`. Открой вкладку **Actions →
Build → Run workflow**, после сборки скачай jar из артефактов. Java устанавливать не нужно.

## Установка

1. Установи Forge 1.16.5 и положи в `mods/` мод **Ripples of the Past**.
2. Положи собранный `RotP-The-World-OVA-*.jar` в папку `mods/`.
3. Запусти игру.

## Разработка

```bat
gradlew.bat runClient
```

Запускает клиент с модом и Ripples of the Past для отладки.

## Структура проекта

```
src/main/java        — исходный код
src/main/resources   — assets, data, mods.toml, текстуры, звуки
build.gradle         — конфигурация ForgeGradle
gradle.properties    — версии Minecraft/Forge/RotP
```
