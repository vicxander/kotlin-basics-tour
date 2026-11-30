package learn

import kotlin.properties.Delegates
import kotlin.reflect.KProperty

// TOPIC 6: Advanced - delegated properties, custom delegates, DSL builders,
// infix functions, operator invoke/get, inline value classes

class Settings {
    // lazy: computed on first access only
    val expensive: String by lazy {
        println("  computing expensive value...")
        "value"
    }

    // observable: runs a callback every time the value changes
    var theme: String by Delegates.observable("light") { _, old, new ->
        println("  theme changed $old -> $new")
    }
}

// Custom delegate: trims whitespace on every write
class Trimmed(private var value: String = "") {
    operator fun getValue(thisRef: Any?, property: KProperty<*>): String = value
    operator fun setValue(thisRef: Any?, property: KProperty<*>, newValue: String) {
        value = newValue.trim()
    }
}

class Profile {
    var displayName: String by Trimmed()
}

// Type-safe DSL: a builder with receiver lambdas
class HtmlBuilder {
    private val parts = mutableListOf<String>()

    fun p(text: String) {
        parts += "<p>$text</p>"
    }

    fun build(): String = parts.joinToString("\n")
}

fun html(block: HtmlBuilder.() -> Unit): String = HtmlBuilder().apply(block).build()

// Infix function: called without dots and parentheses
infix fun Int.raisedTo(power: Int): Int {
    var result = 1
    repeat(power) { result *= this }
    return result
}

// operator invoke: makes an object callable like a function
class Multiplier(private val factor: Int) {
    operator fun invoke(x: Int): Int = x * factor
}

// operator get: makes obj[index] work
class Grid(private val width: Int, private val cells: IntArray) {
    operator fun get(row: Int, col: Int): Int = cells[row * width + col]
}

// Inline value class: wraps a String with no extra object cost at runtime
@JvmInline
value class Email(val raw: String) {
    init {
        require('@' in raw) { "invalid email: $raw" }
    }
}

fun advancedDemo() {
    println("== Advanced ==")

    val settings = Settings()
    println("before lazy access")
    println(settings.expensive)
    println(settings.expensive)           // computed only once
    settings.theme = "dark"

    val profile = Profile()
    profile.displayName = "   Ann   "
    println("[${profile.displayName}]")

    println(
        html {
            p("Hello")
            p("DSL")
        }
    )

    println(2 raisedTo 10)

    val triple = Multiplier(3)
    println(triple(7))                    // calls invoke()

    val grid = Grid(2, intArrayOf(1, 2, 3, 4))
    println(grid[1, 0])                   // calls get()

    println(Email("ann@example.com").raw)
}
