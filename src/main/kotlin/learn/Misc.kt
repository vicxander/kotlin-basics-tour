package learn

import java.io.File
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.Duration
import java.time.format.DateTimeFormatter
import kotlin.random.Random
import kotlin.system.measureTimeMillis

// TOPIC: Misc standard library - scope functions recap, Random, time, files, input,
// Result, require/check, annotations, reflection-lite, Comparable, Lazy, Regex-free utilities

@Target(AnnotationTarget.CLASS, AnnotationTarget.FUNCTION)
annotation class Demo(val note: String = "")                  // custom annotation

@Demo("annotated")
private class Annotated

private fun checkedDivide(a: Int, b: Int): Int {
    require(b != 0) { "b must not be zero" }                  // validates ARGUMENTS -> IllegalArgumentException
    val r = a / b
    check(r >= 0) { "result must be non-negative" }           // validates STATE -> IllegalStateException
    return r
}

private fun vararg(vararg xs: Int, label: String = "sum"): String = "$label=${xs.sum()}"

private fun swap(p: Pair<Int, Int>) = p.second to p.first

private tailrec fun gcdTail(a: Int, b: Int): Int = if (b == 0) a else gcdTail(b, a % b)

private fun <T> T.also2(block: (T) -> Unit): T { block(this); return this }

fun miscDemo() {
    println("\n== Misc standard library ==")

    // ---- Scope functions: it vs this, return lambda result vs the object ----
    val text = "scope"
    println(text.let { it.uppercase() })                      // it, returns lambda result
    println(text.run { uppercase() })                         // this, returns lambda result
    println(with(text) { length })                            // this, returns lambda result (not an extension)
    println(StringBuilder().apply { append("a"); append("b") })   // this, returns the object
    println(text.also { println("also saw $it") })            // it, returns the object
    println(text.takeIf { it.length > 3 })                    // object or null
    println(text.takeUnless { it.length > 3 })
    println(text.also2 { })

    // ---- Random ----
    val rnd = Random(42)                                      // seeded = repeatable
    println("${rnd.nextInt(10)} ${rnd.nextInt(5, 10)} ${rnd.nextDouble() < 1} ${rnd.nextBoolean() in listOf(true, false)}")
    println(listOf(1, 2, 3).random() in 1..3)
    println((1..6).random() in 1..6)
    println(java.util.UUID.randomUUID().toString().length)

    // ---- Date and time (java.time) ----
    val date = LocalDate.of(2024, 2, 28)
    println("${date.plusDays(2)} ${date.dayOfWeek} ${date.isLeapYear} ${date.monthValue} ${date.lengthOfMonth()}")
    val dt = LocalDateTime.of(2024, 1, 15, 13, 45, 30)
    println(dt.format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss")))
    println(LocalDate.parse("2024-12-25").dayOfYear)
    println(Duration.ofMinutes(135).toHours())
    println(java.time.temporal.ChronoUnit.DAYS.between(date, LocalDate.of(2024, 3, 10)))
    println(LocalDate.now().year >= 2024)
    println(kotlin.time.Duration.parse("1h 30m").inWholeMinutes)

    // ---- Timing ----
    val ms = measureTimeMillis { (1..100_000).sum() }
    println("measured ${ms >= 0}")
    val timed = kotlin.time.measureTimedValue { 6 * 7 }
    println("value=${timed.value}")

    // ---- Files (java.io + Kotlin extensions) ----
    val file = File.createTempFile("kotlin-demo", ".txt")
    file.writeText("line1\nline2\n")
    file.appendText("line3\n")
    println(file.readText().trim().replace("\n", "|"))
    println(file.readLines())
    file.forEachLine { print("[$it]") }
    println()
    file.useLines { lines -> println(lines.count()) }
    file.bufferedWriter().use { it.write("rewritten") }
    println(file.readText())
    println("${file.exists()} ${file.length()} ${file.extension} ${file.name.endsWith(".txt")} ${file.isDirectory}")
    file.delete()
    println(file.exists())

    // ---- Reading input (nothing to type here, so we only show the pattern) ----
    // val line: String? = readLine()           // null at end of input
    // val n = readln().toInt()                 // throws at end of input
    // val sc = java.util.Scanner(System.`in`); val x = sc.nextInt()
    println("stdin patterns shown in comments (readLine / readln / Scanner)")

    // ---- Result ----
    val ok: Result<Int> = Result.success(1)
    val bad: Result<Int> = Result.failure(IllegalStateException("nope"))
    println("${ok.getOrNull()} ${bad.getOrNull()} ${bad.exceptionOrNull()?.message} ${bad.getOrDefault(-1)}")
    println(runCatching { "x".toInt() }.map { it + 1 }.recover { -1 }.getOrThrow())
    println(ok.fold(onSuccess = { "yes $it" }, onFailure = { "no" }))
    println(bad.onFailure { println("handled ${it.message}") }.isFailure)

    // ---- require / check / assert / error / TODO ----
    println(checkedDivide(10, 2))
    println(runCatching { checkedDivide(1, 0) }.exceptionOrNull())
    println(runCatching { checkedDivide(-4, 2) }.exceptionOrNull())
    println(runCatching { requireNotNull(null as String?) { "was null" } }.exceptionOrNull()?.message)
    println(runCatching { error("custom") }.exceptionOrNull()?.javaClass?.simpleName)
    println(runCatching { TODO("later") }.exceptionOrNull()?.javaClass?.simpleName)
    println(runCatching { listOf(1).first { it > 5 } }.exceptionOrNull()?.javaClass?.simpleName)
    println(runCatching { listOf(1)[5] }.exceptionOrNull()?.javaClass?.simpleName)
    println(runCatching { "abc".toInt() }.exceptionOrNull()?.javaClass?.simpleName)
    println(runCatching { null!! }.exceptionOrNull()?.javaClass?.simpleName)

    // ---- Annotations and reflection basics ----
    println(Annotated::class.annotations.map { it.annotationClass.simpleName })
    println(Annotated::class.simpleName)
    println(::swap.name)
    println(listOf(1, 2).map(::swapSingle))
    println(::gcdTail.invoke(48, 18))
    println(String::length.invoke("four"))                   // function reference
    println(listOf("a", "bb").map(String::length))
    val plusRef: (Int, Int) -> Int = Int::plus; println(plusRef(1, 2))
    val ref: (Int, Int) -> Int = ::gcdTail
    println(ref(100, 75))
    println(::swapSingle is Function1<*, *>)

    // ---- Varargs, spread, named, default ----
    println(vararg(1, 2, 3))
    println(vararg(*intArrayOf(4, 5), label = "arr"))         // spread operator *
    println(swap(1 to 2))
    println(gcdTail(48, 18))

    // ---- Lazy / lateinit / observable ----
    val expensive by lazy { println("computing..."); 99 }
    println("before access")
    println(expensive)                                        // computed once
    println(expensive)

    // ---- Destructuring in lambdas and for ----
    mapOf("a" to 1).forEach { (k, v) -> println("$k->$v") }
    listOf(1 to 2).forEach { (a, b) -> println(a + b) }

    // ---- Function types: lambdas, anonymous functions, references, receivers ----
    val sum: (Int, Int) -> Int = { a, b -> a + b }
    val sq = fun(x: Int): Int { return x * x }               // anonymous function
    val greetFn: String.() -> String = { "hi $this" }         // function type with receiver
    val nullableFn: ((Int) -> Int)? = null
    println("${sum(1, 2)} ${sq(4)} ${"bob".greetFn()} ${nullableFn?.invoke(3)}")
    fun makeCounter(): () -> Int { var c = 0; return { ++c } }   // closure captures c
    val counter = makeCounter()
    counter(); counter()
    println(counter())
    fun compose(f: (Int) -> Int, g: (Int) -> Int): (Int) -> Int = { g(f(it)) }
    println(compose({ it + 1 }, { it * 2 })(5))
    fun curry(a: Int): (Int) -> Int = { b -> a + b }
    println(curry(1)(2))
    println(listOf(1, 2, 3).map { it * 2 }.filter { it > 2 }.sum())
    println(run { val tmp = 5; tmp * 2 })                     // run as a block that yields a value
    val result = listOf(1, 2, 3).forEach { if (it == 2) return@forEach; print("v$it ") }   // local return label
    println(result)

    // ---- Local functions, nested function ----
    fun outer(x: Int): Int {
        fun inner(y: Int) = x * y
        return inner(3)
    }
    println(outer(5))

    // ---- Infix, operator, extension property ----
    infix fun Int.times2(o: Int) = this * o * 2
    println(3 times2 4)
    fun Int.isEven() = this % 2 == 0
    println(4.isEven())

    // ---- Nothing?, Any?, nullable generics ----
    val nothingNull: Nothing? = null
    println(nothingNull)

    // ---- Environment / system ----
    println(System.getProperty("java.version").isNotEmpty())
    println(System.getenv("PATH") != null)
    println(Runtime.getRuntime().availableProcessors() > 0)
    println(System.currentTimeMillis() > 0)
    println(System.lineSeparator().length in 1..2)
    println(args0().size)

    // ---- Equality contracts: equals / hashCode / toString / compareTo ----
    class Version(val major: Int, val minor: Int) : Comparable<Version> {
        override fun compareTo(other: Version) = compareValuesBy(this, other, { it.major }, { it.minor })
        override fun equals(other: Any?) = other is Version && major == other.major && minor == other.minor
        override fun hashCode() = 31 * major + minor
        override fun toString() = "v$major.$minor"
    }
    println(listOf(Version(1, 5), Version(1, 2), Version(0, 9)).sorted())
    println(Version(1, 0) == Version(1, 0))
    println(setOf(Version(1, 0), Version(1, 0)).size)
    println(Version(2, 0) > Version(1, 9))
    println(maxOf(Version(1, 0), Version(1, 1)))
}

private fun swapSingle(x: Int) = x * 2
private fun args0(): List<String> = emptyList()
