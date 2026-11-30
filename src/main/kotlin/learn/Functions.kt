package learn

// TOPIC 2: Functions - default/named args, varargs, lambdas, higher-order,
// extensions, inline/reified, tailrec, scope functions

fun greet(name: String, greeting: String = "Hello"): String = "$greeting, $name!"

fun sumAll(vararg numbers: Int): Int = numbers.sum()

// Higher-order function: takes a function as a parameter
fun applyTwice(x: Int, op: (Int) -> Int): Int = op(op(x))

// inline + reified: the type T is available at runtime
inline fun <reified T> typeName(): String = T::class.simpleName ?: "unknown"

// Extension function: adds a method to an existing type
fun String.shout(): String = uppercase() + "!"

// Extension property
val String.wordCount: Int
    get() = split(" ").filter { it.isNotBlank() }.size

// tailrec: the compiler turns this into a loop, so it does not overflow the stack
tailrec fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)

fun factorial(n: Int): Long {
    // Local function
    fun loop(k: Int, acc: Long): Long = if (k <= 1) acc else loop(k - 1, acc * k)
    return loop(n, 1L)
}

fun functionsDemo() {
    println("== Functions ==")

    println(greet("Ann"))                      // default argument
    println(greet(greeting = "Hi", name = "Bob")) // named arguments
    println(sumAll(1, 2, 3))                   // varargs

    println(applyTwice(3) { it * 2 })          // trailing lambda, implicit 'it'
    val square: (Int) -> Int = { x -> x * x }  // lambda stored in a variable
    println(applyTwice(2, square))

    println(typeName<String>())
    println("kotlin".shout())
    println("one two  three".wordCount)
    println(factorial(10))
    println(gcd(84, 36))

    // Function references
    val lengths = listOf("a", "bbb").map(String::length)
    println(lengths)

    // Scope functions: let, run, with, apply, also
    val len = "scope".let { it.length }                       // returns lambda result
    val label = with(StringBuilder()) { append("a"); append("b"); toString() }
    val list = mutableListOf<Int>().also { it.add(1) }        // returns the object
        .apply { add(2) }                                      // returns the object
    println("$len $label $list")
}
