# Better Time Control

Заготовка Java-мода для Mindustry v8 (build 160). Планируемое назначение — дать игроку возможность управлять ходом игрового времени: ускорять, замедлять и приостанавливать его.

## Структура

- `mod.hjson` — метаданные мода и точка входа.
- `src/main/java/bettertimecontrol/BetterTimeControlMod.java` — точка входа и перемещаемое окно-заготовка; логика управления временем пока не реализована.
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

В Mindustry импортируй JAR через меню модов и перезапусти игру, если она попросит.

Версия игры указана как build 160 в `minGameVersion`. При необходимости её можно уточнить под конкретную сборку v8.

Окно добавляется в HUD после загрузки карты и скрывается при выходе в главное меню.
