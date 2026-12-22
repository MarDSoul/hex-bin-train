package app.mardsoul.hexbintrain.domain.model

enum class GameLevel(
    val gamePace: GamePace
) {
    LEVEL_1(GamePace.PACE_1),
}

enum class GamePace(
    val secondsOnTask: Int,
    val scoreNextLevel: Int
) {
    PACE_1(
        secondsOnTask = 8,
        scoreNextLevel = 1024
    )
}
