package learn

// TOPIC 8: Error handling - exceptions, runCatching, custom result types,
// Nothing type, use() for resources

// A small result type with two cases
sealed interface Outcome<out T> {
    data class Ok<T>(val value: T) : Outcome<T>
    data class Err(val message: String) : Outcome<Nothing>
}

fun parseAge(text: String): Outcome<Int> {
    val n = text.toIntOrNull() ?: return Outcome.Err("not a number: $text")
    return if (n in 0..150) Outcome.Ok(n) else Outcome.Err("out of range: $n")
}

// Nothing: a function that never returns normally
fun fail(message: String): Nothing = throw IllegalArgumentException(message)

fun errorHandlingDemo() {
    println("== Error handling ==")

    println(parseAge("42"))
    println(parseAge("x"))
    println(parseAge("200"))

    // runCatching wraps an exception into a Result
    val result = runCatching { "abc".toInt() }
    println("isFailure=${result.isFailure}")
    println(runCatching { "7".toInt() }.getOrDefault(-1))

    // Standard checks throw specific exceptions
    try {
        check(false) { "bad state" }
    } catch (e: IllegalStateException) {
        println("caught: ${e.message}")
    }

    // finally always runs
    try {
        fail("boom")
    } catch (e: IllegalArgumentException) {
        println("caught: ${e.message}")
    } finally {
        println("finally runs")
    }

    // use() closes the resource automatically
    java.io.StringReader("resource").use { reader ->
        println("first char: ${reader.read().toChar()}")
    }
}
