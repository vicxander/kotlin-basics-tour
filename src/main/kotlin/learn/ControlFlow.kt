package learn

// TOPIC: Control flow - if/else, when (Kotlin's "switch"), for, while, do..while,
// break/continue, labels, ranges, repeat, early return

private fun describe(x: Any?): String = when (x) {   // when with different kinds of branch conditions
    null -> "null"
    0, 1 -> "zero or one"                      // several values in one branch
    in 2..9 -> "single digit"                  // range check
    !in 10..99 -> "not two digit"              // negated range check
    is String -> "String(${x.length})"         // type check with smart cast
    is List<*> -> "List of ${x.size}"
    else -> "something else: $x"
}

private enum class Day { MON, TUE, WED, SAT, SUN }

private fun dayType(d: Day): String = when (d) {          // exhaustive over an enum: no else needed
    Day.SAT, Day.SUN -> "weekend"
    Day.MON, Day.TUE, Day.WED -> "weekday"
}

private fun firstNegative(list: List<Int>): Int? {
    for (x in list) if (x < 0) return x                   // early return from inside a loop
    return null
}

fun controlFlowDemo() {
    println("\n== Control flow ==")

    // ---- if / else if / else (an expression, so it can be assigned) ----
    val score = 72
    val grade = if (score >= 90) "A" else if (score >= 70) "B" else "C"
    println("grade=$grade")
    if (score in 50..100 && score % 2 == 0) println("passing and even")

    // ---- when = switch ----
    // 1) with a subject
    val code = 2
    when (code) {
        1 -> println("one")
        2 -> println("two")                   // no fallthrough and no 'break' needed
        3, 4 -> println("three or four")
        else -> println("other")
    }
    // 2) without a subject: each branch is a boolean condition (replaces if/else-if chains)
    val temp = 25
    val feel = when {
        temp < 0 -> "freezing"
        temp < 20 -> "cold"
        temp < 30 -> "warm"
        else -> "hot"
    }
    println("feel=$feel")
    // 3) different condition kinds
    for (v in listOf(null, 1, 5, 50, "hey", listOf(1, 2), 500)) println("describe($v) = ${describe(v)}")
    // 4) enum
    println("${Day.SAT} is a ${dayType(Day.SAT)}, ${Day.MON} is a ${dayType(Day.MON)}")
    // 5) capture the subject in a variable (Kotlin 1.3+)
    when (val len = "kotlin".length) {
        in 0..3 -> println("short $len")
        else -> println("long $len")
    }
    // 6) branch with a block; the last expression is the value
    val result = when (code) {
        2 -> {
            val doubled = code * 2
            "doubled=$doubled"
        }
        else -> "n/a"
    }
    println(result)

    // ---- for loops ----
    for (i in 1..5) print("$i ")                   // 1..5 inclusive
    println()
    for (i in 1 until 5) print("$i ")              // 1..4 (end exclusive)
    println()
    for (i in 1..<5) print("$i ")                  // same as 'until' (rangeUntil operator)
    println()
    for (i in 10 downTo 1 step 3) print("$i ")     // 10 7 4 1
    println()
    for (i in 0..20 step 5) print("$i ")           // step
    println()
    for (c in 'a'..'e') print("$c ")               // char ranges
    println()
    val items = listOf("x", "y", "z")
    for (item in items) print("$item ")            // iterate elements
    println()
    for (i in items.indices) print("$i=${items[i]} ")   // iterate indices
    println()
    for ((i, item) in items.withIndex()) print("$i:$item ")  // index + element
    println()
    for ((k, v) in mapOf("a" to 1, "b" to 2)) print("$k->$v ")   // map entries
    println()
    repeat(3) { print("repeat#$it ") }             // repeat(n) { index -> }
    println()
    (1..3).forEach { print("fe$it ") }             // functional style
    println()

    // ---- while ----
    var n = 3
    while (n > 0) {                               // condition checked BEFORE each pass
        print("while n=$n ")
        n--
    }
    println()

    // ---- do..while ----
    var m = 0
    do {                                          // body runs at least once; condition checked AFTER
        print("do-while m=$m ")
        m++
    } while (m < 3)
    println()
    var once = 100
    do { println("do-while runs once even though once>3 (once=$once)") } while (once < 3)

    // ---- break / continue ----
    for (i in 1..10) {
        if (i % 2 == 0) continue                  // skip to next iteration
        if (i > 7) break                          // leave the loop
        print("odd=$i ")
    }
    println()

    // ---- labels: break/continue the OUTER loop ----
    outer@ for (i in 1..3) {
        for (j in 1..3) {
            if (j == 2) continue@outer            // jump to next i
            if (i == 3) break@outer               // leave both loops
            print("($i,$j) ")
        }
    }
    println()

    // ---- break out of an infinite loop ----
    var tries = 0
    while (true) {
        tries++
        if (tries == 4) break
    }
    println("tries=$tries")

    // ---- early return / loop with result ----
    println("firstNegative=${firstNegative(listOf(3, 4, -2, -9))}")

    // ---- ranges as values ----
    val r = 1..10
    println("5 in r? ${5 in r}, 11 in r? ${11 in r}, ${r.first}..${r.last}, step=${r.step}, count=${r.count()}")
    println((1..10 step 3).toList())
    println((10 downTo 1).toList().take(3))
    println(('a'..'f').toList())
    println((1..0).isEmpty())                     // empty range

    // ---- Unit-returning when/if used as statements are fine without else ----
    if (score > 100) println("never printed")

    // ---- TODO() and error() are expressions of type Nothing ----
    val maybe: String? = "value"
    val safe = maybe ?: error("maybe was null")   // throws IllegalStateException when null
    println(safe)
}
