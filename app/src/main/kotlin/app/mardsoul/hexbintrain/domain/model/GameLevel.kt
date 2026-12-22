package app.mardsoul.hexbintrain.domain.model

enum class GameLevel(
    val gamePace: GamePace
) {
    LEVEL_1(GamePace.PACE_1),
    LEVEL_2(GamePace.PACE_1)
}

enum class GamePace(
    val secondsOnTask: Int,
    val scoreNextLevel: Int
) {
    PACE_1(
        secondsOnTask = 8,
        scoreNextLevel = 10 //TODO: change to 1024 on release
    )
}
