package learn

import kotlin.math.max

fun describeInput(input: Any?): String = when(input) {
    null -> "null input"
    0, 1 -> "none or zero"
    in 1..9 -> "single digit"
    is String -> "String input with length =  (${input.length})"
    is List<*> -> "List with size ${input.size}"
    else -> "Other input"
}

fun printEvenNumbers(input: Int): String = (1..input).filter {
    current -> current % 2 == 0
}.toString()

fun bubbleSort(data: IntArray): IntArray {
    val n = data.size;
    for (i in 0 until n-1) {
        for (j in 0 until n - i -1) {
            if (data[j] > data[j + 1]) {
                val temp = data[j]
                data[j] = data[j + 1]
                data[j + 1] = temp
            }
        }
    }
    return data
}

fun printBubbleSort(data: IntArray) {
    println(bubbleSort(data).contentToString())
}
