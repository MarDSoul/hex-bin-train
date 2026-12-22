package app.mardsoul.hexbintrain.domain.game.generator

fun Int.toBinStr(): String {
    return this.toString(2)
        .padStart(8, '0')
}

fun Int.toBinByNibblesStr(): String {
    return this.toString(2)
        .padStart(8, '0')
        .chunked(4)
        .joinToString(" ")
}

fun Int.toHexStr(): String {
    return this.toString(radix = 16)
        .padStart(2, '0')
        .uppercase()
}