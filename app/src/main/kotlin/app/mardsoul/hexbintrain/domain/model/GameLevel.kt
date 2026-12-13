package app.mardsoul.hexbintrain.domain.model

enum class GameLevel(
    val secondsOnTask: Long, //TODO: change to Int
    val scoreNextLevel: Int
) {
    LEVEL_1(
        secondsOnTask = 10L,
        scoreNextLevel = 1000
    )
}