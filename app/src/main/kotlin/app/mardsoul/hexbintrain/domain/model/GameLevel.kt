package app.mardsoul.hexbintrain.domain.model

enum class GameLevel(
    val gamePace: GamePace
) {
    LEVEL_1(GamePace.PACE_8_1024),
    LEVEL_2(GamePace.PACE_16_2048),
    LEVEL_3(GamePace.PACE_16_2048),
    LEVEL_4(GamePace.PACE_32_4096)
}

enum class GamePace(
    val secondsOnTask: Int,
    val scoreNextLevel: Int
) {
    PACE_8_1024(
        secondsOnTask = 8,
        scoreNextLevel = 10 //TODO: change to 1024 on release
    ),
    PACE_16_2048(
        secondsOnTask = 16,
        scoreNextLevel = 10 //TODO: change to 2048 on release
    ),
    PACE_32_4096(
        secondsOnTask = 32,
        scoreNextLevel = 10 //TODO: change to 4096 on release
    )
}
