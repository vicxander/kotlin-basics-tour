package learn

// TOPIC 1: Basics - variables, types, strings, null safety, control flow

fun basicsDemo() {
    println("== Basics ==")

    // val = read-only, var = mutable
    val name = "Kotlin"
    var counter = 0
    counter++

    // Type inference, with an explicit type when you want one
    val version: Double = 2.1
    val big: Long = 1_000_000L
    println("$name $version $big counter=$counter")

    // String templates
    val a = 3
    val b = 4
    println("Sum of $a and $b is ${a + b}")

    // Raw strings with trimIndent
    val json = """
        {"lang": "$name"}
    """.trimIndent()
    println(json)

    // Null safety: String? can be null, String cannot
    var nickname: String? = null
    println("Length: ${nickname?.length ?: 0}")   // safe call + elvis default
    nickname = "Kot"
    println("Length: ${nickname.length}")          // smart cast after assignment

    // !! asserts non-null and throws NullPointerException if it is null - avoid it
    val forced: String? = "!"
    println(forced!!.uppercase())

    // if and when are expressions
    val max = if (a > b) a else b
    val size = when (max) {
        in 0..5 -> "small"
        in 6..10 -> "medium"
        else -> "large"
    }
    println("max=$max size=$size")

    // Loops
    for (i in 1..3) print("$i ")
    println()
    for (i in 10 downTo 0 step 5) print("$i ")
    println()
    var n = 0
    while (n < 3) n++
    println("n=$n")

    // Labeled break
    outer@ for (i in 1..3) {
        for (j in 1..3) {
            if (i * j == 4) {
                println("found $i * $j")
                break@outer
            }
        }
    }

    // Arrays
    val nums = intArrayOf(1, 2, 3)
    println("sum=${nums.sum()} first=${nums[0]}")

    // is-check with smart cast
    val thing: Any = "hello"
    if (thing is String) println("String of length ${thing.length}")

    // Safe parsing
    val parsed = "42".toInt()
    val notANumber = "x".toIntOrNull()
    println("$parsed $notANumber")
}
