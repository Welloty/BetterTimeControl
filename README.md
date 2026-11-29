# Better Time Control

Java-мод для Mindustry v8 (build 160), позволяющий менять скорость игрового времени.

## Структура

- `mod.hjson` — метаданные мода и точка входа.
- `src/main/java/bettertimecontrol/BetterTimeControlMod.java` — точка входа и перемещаемое окно с ползунком скорости игры от 0% до 300%.
- `build.gradle`, `settings.gradle` — сборка Java-мода.

## Сборка

Нужны Java и Gradle. В Termux команды `gradle` и `java` доступны после установки соответствующих пакетов. Для Android запускай задачу `deploy` из корня проекта:

```sh
gradle deploy
```

Она соберёт обычные Java-классы и Android DEX в один мод. Готовый файл появится в `build/libs/better-time-control.jar`. Обычный `gradle build` создаёт только desktop JAR, он не подходит для импорта в Android-версию игры.

Для передачи файла в общую папку Android сначала один раз выполни `termux-setup-storage`, затем:

```sh
cp build/libs/better-time-control.jar ~/storage/downloads/
```

Русские строки в Java-коде компилируются в UTF-8.

В Mindustry импортируй JAR через меню модов и перезапусти игру, если она попросит.

Версия игры указана как build 160 в `minGameVersion`. При необходимости её можно уточнить под конкретную сборку v8.

Окно добавляется в HUD после загрузки карты и скрывается при выходе в главное меню.
