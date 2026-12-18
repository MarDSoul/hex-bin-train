# Architecture

## Overview

Single-module application.

### Global state

- current level
- total score (separated by level)
- settings (theme)

### Main functions

- game session
- select level
- show stat

### Conditions

- *Domain layers* must not depend on *Android SDK*. For simplify migration to *CMP/KMP*. Not fact
  but possible.
- *Domain layers* can depend on *DI* library (*Hilt* in the current case)
- *Data* implements persistence-related interfaces defined in *Domain*

### Screen architecture

Each screen (except *About*) has a dedicated *UseCase* that serves as the primary entry point to the
screen's functionality:

- the *Presentation* layer interacts with *Domain* through the screen's *UseCase*
- screens may use shared domain state
- screen don't communicate (except *Navigation*) with each other directly

## Persistence

Application data is divided between 3 storage solutions:

- **Preferences DataStore** - for the UI theme
- **Proto DataStore** - for the current game progress and temporary daily statistics
- **Room** - daily statistics

### Game progress

Global game is kept in structures in the *DataStore*:

```mermaid
classDiagram
    class GameProgressProto {
        string current_level
        DailyScoreProto daily_score
        map~string, int~ total_score
    }

    class DailyScoreProto {
        int date
        map~string, DailyScoreEntryProto~ score_by_level
    }

    class DailyScoreEntryProto {
        int attempts
        int score
    }

    GameProgressProto *-- DailyScoreProto
    DailyScoreProto *-- DailyScoreEntryProto
```

`total_score` is used to determine level availability and display overall progress. Scores from
previous level are considered when checking to unlock a condition of next level. However, scores of
each level are independent.

### Daily statistics persistence

```mermaid
stateDiagram-v2
    [*] --> check_date: App start / Add score
    check_date --> add_score: Date matches
    check_date --> save_stat: Date differs

    state save_stat {
        [*] --> transfer_to_Room
        transfer_to_Room --> clear_daily_DataStore
        clear_daily_DataStore --> set_cur_date
        set_cur_date --> [*]
    }

    state add_score {
        [*] --> update_total_score
        update_total_score --> update_daily_score
        update_daily_score --> [*]
    }

    save_stat --> add_score
    add_score --> [*]
```

- Each score update both data:
    - `daily_score.score_by_level`
    - `total_score`
- Both updates must be performed atomically with a single transaction
- *Room* is not update on every answer

When the application starts and when a score is added, the stored date is checked against the
current date.

If the dates differ:

1. The daily statistic transfer into *Room*
2. The `daily_score` becomes cleared
3. The current date is set in `daily_score`
4. The `total_score` is **unchanged**

The transfer operation must be idempotent. The order of operations is important: clearing data from
the `daily_score` must be after successful persistence in *Room*. Therefore, the persistence
mechanics is not depend on *Activity*, *ViewModel* and other lifecycles scopes.

## Game session

### Presentation layer

- show task
- processing user input
- show issue if an answer is wrong
- display current score of level and timer

It makes sense using *Android resources* for getting strings for task description. *Domain layer*
sends task, based on level, with `enum`. A special class or extension function will map `enum` to
`@StringRes`. Next, the`composable` function will get a value of `string`. This is for ensuring
changing localization (if it will be) during session.

### Domain layer

- task generation (based on Level)
- checking answer
- update daily and total scores though repository interface

Game session components exist only during the *Game session*, except shared progress-related
components.

### Data layer

- provides access to current game progress
- persists score updates in *Proto DataStore*
- transfer daily stat to *Room*

Using *repository* implementations with providing access to *Room* and *DataStore*.

## Selecting level

### Presentation layer

- show list of all levels with descriptions and progresses
- show available levels
- selecting current level

### Domain layer

- keep global state of level
- at the start of application gets the last level from *data layer*

Class instances exist as `singleton`.

### Data layer

- realizes interface for getting level from internal storage like *data store* of *local database*

## Showing statistics

### Presentation layer

- show graphics on each level progresses

### Domain layer

- `UseCase` class for getting stat via interfaces
- combine statistics from *DataStore* and *Room*

Class instances exist only during the *Showing statistic*.

### Data layer

- realizes interface for getting stat from internal storages

Repository that provides access to the *DataStore* and *Room* exists as `singleton`.