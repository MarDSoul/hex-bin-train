package app.mardsoul.hexbintrain.domain.game

sealed interface TaskType {
    enum class Conversion : TaskType {
        BIN_TO_HEX,
        HEX_TO_BIN
    }

    enum class LogicalOp : TaskType {
        NOT, AND, OR, XOR
    }
}