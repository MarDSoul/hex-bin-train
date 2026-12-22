package app.mardsoul.hexbintrain.domain.model

enum class GameLevel(
    val secondsOnTask: Int,
    val scoreNextLevel: Int
) {
    LEVEL_1(
        secondsOnTask = 8,
        scoreNextLevel = 1024
    )
}