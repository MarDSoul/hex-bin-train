# Architecture

## Overview

Single-module application.

## Domain layer

### Models

- task

```kotlin
data class Task(
    val originalValue: Int
)
```

- sublevel

```kotlin
data class Sublevel(
    val tasksSet: Set<Task>
)
```

- level

```kotlin
data class Level(
    val sublevelsList: List<Sublevel>
)
```

- checking answer

```kotlin
class AnswerChecker() {
    private var task: Task
    fun isAnswerCorrect(userInput: Int): Boolean
}
```
