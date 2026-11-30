package learn

// TOPIC 4: Collections - read-only vs mutable, transformations, maps,
// destructuring, sequences (lazy evaluation)

fun collectionsDemo() {
    println("== Collections ==")

    val fruits = listOf("apple", "banana", "cherry", "date")  // read-only List
    val mutable = mutableListOf(1, 2, 3)                       // MutableList
    mutable.add(4)
    val ages = mapOf("Ann" to 20, "Bob" to 31)
    val unique = setOf(1, 1, 2)
    println("unique=$unique")

    // Transformations
    println(fruits.filter { it.length > 5 }.map { it.uppercase() })
    println(fruits.associateWith { it.length })
    println(ages.entries.filter { it.value > 25 }.map { it.key })
    println(fruits.groupBy { it.length })
    println(fruits.partition { it.contains('a') })

    // Aggregations
    println(mutable.fold(0) { acc, x -> acc + x })     // with a starting value
    println(mutable.reduce { acc, x -> acc * x })      // no starting value
    println(mutable.sumOf { it * 2 })
    println(fruits.joinToString(prefix = "[", postfix = "]"))

    // Finding elements
    println(fruits.first { it.startsWith("b") })
    println(fruits.firstOrNull { it.startsWith("z") }) // null instead of exception

    // Combining collections
    println(fruits.zip(1..4) { fruit, n -> "$n-$fruit" })
    println(fruits.chunked(2))
    println(mutable.windowed(2))

    // Destructuring
    val (first, second) = fruits
    println("$first, $second")
    val (name, age) = "Ann" to 20
    println("$name is $age")
    for ((key, value) in ages) println("$key is $value")

    // Index-aware iteration
    fruits.forEachIndexed { i, fruit -> if (i < 2) println("$i: $fruit") }

    // Mutable map with a counting pattern
    val counts = mutableMapOf<Char, Int>()
    for (ch in "hello") counts[ch] = (counts[ch] ?: 0) + 1
    println(counts)

    // Sequence: lazy, so elements are processed one at a time and only as needed
    val firstThreeEvenSquares = generateSequence(1) { it + 1 }
        .map { it * it }
        .filter { it % 2 == 0 }
        .take(3)
        .toList()
    println(firstThreeEvenSquares)
}
