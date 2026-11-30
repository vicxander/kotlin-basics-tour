package learn

// TOPIC 5: Generics - type parameters, bounds, variance (in/out), star projection

class Box<T>(val item: T) {
    // Generic method with its own type parameter R
    fun <R> map(transform: (T) -> R): Box<R> = Box(transform(item))
}

// Upper bound: T must be Comparable
fun <T : Comparable<T>> maxOf3(a: T, b: T, c: T): T = maxOf(a, maxOf(b, c))

// Multiple bounds with where
fun <T> total(items: List<T>): Double where T : Number = items.sumOf { it.toDouble() }

// out = covariant: a Source<String> can be used where a Source<Any> is expected (producer)
interface Source<out T> {
    fun next(): T
}

// in = contravariant: a Sink<Any> can be used where a Sink<String> is expected (consumer)
interface Sink<in T> {
    fun accept(value: T)
}

class StringSource(private val items: List<String>) : Source<String> {
    private var index = 0
    override fun next(): String = items[index++ % items.size]
}

// Star projection: accepts a List of any element type, read-only use only
fun printAll(items: List<*>) {
    items.forEach { print("$it ") }
    println()
}

fun genericsDemo() {
    println("== Generics ==")

    val label = Box(21).map { it * 2 }.map { "answer=$it" }
    println(label.item)

    println(maxOf3(3, 9, 4))
    println(maxOf3("pear", "apple", "zebra"))

    val src: Source<Any> = StringSource(listOf("x", "y"))  // covariance
    println(src.next())

    val sink: Sink<String> = object : Sink<Any> {          // contravariance
        override fun accept(value: Any) = println("got $value")
    }
    sink.accept("hi")

    printAll(listOf(1, "two", 3.0))
    println(total(listOf(1, 2.5, 3L)))
}
