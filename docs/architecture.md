# Architecture

## Overview

Single-module application.

Global state:
- current Level
- settings (theme)

There are main functions:
- game session
- select level
- show stat

Conditions:
- *Domain layers* must not depend on *Android SDK*. For simplify migration to *CPM/KMP*. Not fact but possible.
- *Data* implements persistence-related interfaces defined in *Domain*

## Game session

### Presentation layer
- show task
- processing user input
- show issue if an answer is wrong

It makes sense using *Android resources* for getting strings for task description. *Domain layer* sends task, based on level, with `enum`. A special class will map `enum` to `@StringRes`. Next, the `composable` function will get a value of `string`. This is for ensuring changing localization (if it will be) during session.

### Domain layer
- task generation (based on Level)
- checking answer
- send a stat of game session into *data layer*

Class instances exist only during the *Game session*.

### Data layer
- saving statistic when the game session ends

Using *repository* with providing access to a *local database*.

## Selecting level

### Presentation layer
- show list of available levels

### Domain layer
- keep global state of level
- at the start of application gets the last level from *data layer*

Class instances exist as `singleton`.

### Data layer
- realizes interface for getting level from internal storage like *data store* of *local database*

## Showing statistic

### Presentation layer
- show graphic

### Domain layer
- `UseCase` class/classes for getting stat via interface
- interface for getting stat from *data layer*

Class instances exist only during the *Showing statistic*.

### Data layer
- realizes interface for getting stat from internal storage like *local database*

Repository that provides access to the *database* exists as `singleton`.