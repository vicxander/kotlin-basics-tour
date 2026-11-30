package learn

// TOPIC: Collections in depth - arrays, list/set/map operations, sorting, searching,
// slicing, flattening, grouping, mutation, copying, iterators, sequences, ranges

fun collectionsInDepthDemo() {
    println("\n== Collections in depth ==")

    // ---- Arrays ----
    val arr = arrayOf(3, 1, 2)
    val ints = intArrayOf(5, 4, 3)                 // primitive IntArray (no boxing)
    val zeros = IntArray(3)                        // [0, 0, 0]
    val squares = Array(4) { it * it }             // init lambda
    val empty = emptyArray<String>()
    arr[0] = 9
    println("${arr.toList()} ${ints.toList()} ${zeros.toList()} ${squares.toList()} ${empty.size}")
    println("${arr.size} ${arr.sum()} ${arr.max()} ${arr.sorted()} ${ints.reversedArray().toList()} ${arr.contentToString()}")
    println(arr.copyOf(5).toList())
    println(arr.copyOfRange(1, 3).toList())
    println(arrayOf(1, 2).contentEquals(arrayOf(1, 2)))
    val twoD = Array(2) { r -> IntArray(3) { c -> r * 3 + c } }
    println(twoD.joinToString { it.joinToString(",") })
    println(twoD[1][2])
    ints.sort()
    println(ints.toList())
    ints.fill(0)
    println(ints.toList())

    // ---- Creating collections ----
    val list = listOf(5, 3, 8, 1, 9, 2)
    val mlist = mutableListOf(1, 2, 3)
    val alist = ArrayList<Int>()
    val set = setOf(3, 1, 2, 3)
    val mset = mutableSetOf("a")
    val lhs = linkedSetOf(3, 1, 2)                 // keeps insertion order
    val sorted = sortedSetOf(3, 1, 2)              // TreeSet
    val map = mapOf("a" to 1, "b" to 2)
    val mmap = mutableMapOf("a" to 1)
    val tree = sortedMapOf("b" to 2, "a" to 1)     // TreeMap
    val e = emptyList<Int>()
    val built = buildList { add(1); add(2); addAll(listOf(3, 4)) }
    val filled = List(3) { "item$it" }
    println("$list $mlist $alist $set $mset $lhs $sorted $map $mmap $tree $e $built $filled")
    println(listOfNotNull(1, null, 2))
    println(List(3) { 0 })
    println((1..5).toList() + (10..12).toSet())
    println(generateSequence(1) { it * 2 }.take(6).toList())

    // ---- Access ----
    println("${list[0]} ${list.get(1)} ${list.first()} ${list.last()} ${list.getOrNull(99)} ${list.getOrElse(99) { -1 }}")
    println("${list.elementAt(2)} ${list.indexOf(8)} ${list.lastIndexOf(2)} ${list.size} ${list.isEmpty()} ${list.isNotEmpty()}")
    println("${list.contains(8)} ${8 in list} ${list.containsAll(listOf(1, 2))} ${list.indices} ${list.lastIndex}")

    // ---- Mutation ----
    val m = mutableListOf(1, 2, 3, 4, 5)
    m.add(6)
    m.add(0, 0)                                    // insert at index
    m.addAll(listOf(7, 8))
    m += 9                                         // plusAssign
    m -= 0                                         // removes the element 0
    m.remove(7)                                    // remove by value
    m.removeAt(0)                                  // remove by index
    m.removeAll { it % 2 == 0 }                    // remove by condition
    m[0] = 100                                     // set
    println(m)
    m.retainAll { it > 3 }
    println(m)
    m.clear()
    println(m.isEmpty())

    // ---- Transformations ----
    println(list.map { it * 2 })
    println(list.mapIndexed { i, v -> i * v })
    println(list.mapNotNull { if (it > 4) it else null })
    println(list.filter { it > 3 })
    println(list.filterNot { it > 3 })
    println(list.filterIndexed { i, _ -> i % 2 == 0 })
    println(listOf(1, "a", 2.0).filterIsInstance<String>())
    println(listOf(listOf(1, 2), listOf(3)).flatten())
    println(listOf("ab", "cd").flatMap { it.toList() })
    println(list.zip(list.drop(1)))
    println(list.zipWithNext { a, b -> b - a })
    println(listOf(1 to "a", 2 to "b").unzip())
    println(list.withIndex().map { (i, v) -> "$i:$v" })
    println(list.distinct())
    println(listOf("aa", "b", "cc").distinctBy { it.length })
    println(list.reversed())
    println(list.shuffled().size)
    println(list.take(2) + list.takeLast(2))
    println(list.drop(4))
    println(list.takeWhile { it > 2 })
    println(list.dropWhile { it > 2 })
    println(list.slice(1..3))
    println(list.subList(1, 4))
    println(list.chunked(4))
    println(list.windowed(3, step = 2))
    println(list.windowed(3, step = 3, partialWindows = true))
    println(list.partition { it > 4 })
    println(list.plus(10).minus(5))
    println(list - setOf(1, 2) + 100)
    println(list.associate { it to it * it })
    println(list.associateBy { "k$it" })
    println(list.groupBy { it % 3 })
    println(list.groupBy({ it % 3 }, { it * 10 }))
    println(list.groupingBy { it % 3 }.eachCount())
    println(list.runningFold(0) { a, b -> a + b })
    println(list.runningReduce { a, b -> a + b })
    println(list.scan(0) { a, b -> a + b })
    println(list.onEach { }.size)
    println(list.asReversed())
    println(list.toMutableList().apply { sort() })
    println(list.toSet())
    println(list.toTypedArray().size)

    // ---- Aggregation ----
    println("${list.sum()} ${list.count()} ${list.count { it > 3 }} ${list.average()} ${list.max()} ${list.min()}")
    println("${list.maxOrNull()} ${list.minOf { it * 2 }} ${list.maxByOrNull { -it }} ${list.minByOrNull { it }} ${list.sumOf { it * 1.5 }}")
    println("${list.fold(1) { a, b -> a * b }} ${list.reduce { a, b -> a + b }} ${list.foldRight("") { x, acc -> acc + x }}")
    println("${list.any { it > 8 }} ${list.all { it > 0 }} ${list.none { it > 100 }}")
    println("${list.first { it > 5 }} ${list.firstOrNull { it > 50 }} ${list.last { it < 5 }} ${list.find { it == 3 }} ${list.single { it == 9 }}")
    println("${list.indexOfFirst { it > 5 }} ${list.indexOfLast { it < 5 }}")

    // ---- Sorting ----
    println(list.sorted())
    println(list.sortedDescending())
    println(list.sortedBy { -it })
    println(list.sortedByDescending { it })
    val people = listOf("Ann" to 30, "Bob" to 25, "Cid" to 30)
    println(people.sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first }))
    println(people.sortedWith(Comparator { a, b -> a.second.compareTo(b.second) }))
    println(people.maxByOrNull { it.second })
    val sortable = mutableListOf(3, 1, 2)
    sortable.sort()
    sortable.sortDescending()
    sortable.reverse()
    sortable.shuffle()
    println(sortable.size)
    println(listOf(1, 3, 5, 7).binarySearch(5))                 // list must be sorted

    // ---- Sets ----
    val a = setOf(1, 2, 3)
    val b = setOf(3, 4)
    println("${a union b} ${a intersect b} ${a subtract b} ${a + b} ${a - b} ${a.containsAll(b)}")

    // ---- Maps ----
    val ages = mutableMapOf("Ann" to 30, "Bob" to 25)
    ages["Cid"] = 41                               // put
    ages.put("Dee", 22)
    ages.putAll(mapOf("Eve" to 35))
    ages.remove("Dee")
    ages += "Fay" to 28
    println(ages)
    println("${ages["Ann"]} ${ages.get("zzz")} ${ages.getOrDefault("zzz", 0)} ${ages.getValue("Bob")} ${ages.getOrElse("q") { -1 }}")
    println("${ages.keys} ${ages.values} ${ages.size} ${ages.containsKey("Ann")} ${ages.containsValue(25)} ${"Ann" in ages}")
    println(ages.filter { (_, v) -> v > 28 })
    println(ages.filterKeys { it.startsWith("A") })
    println(ages.filterValues { it < 30 })
    println(ages.mapValues { it.value + 1 })
    println(ages.mapKeys { it.key.uppercase() })
    println(ages.map { "${it.key}=${it.value}" })
    println(ages.toList().sortedBy { it.second })
    println(ages.toSortedMap())
    println(ages.maxByOrNull { it.value }?.key)
    println(ages.entries.sortedByDescending { it.value }.map { it.key })
    println(ages.count { it.value > 28 })
    println(ages.any { it.value > 40 })
    println(ages.toMap().plus("Zed" to 1).minus("Ann").size)
    ages.getOrPut("Gus") { 50 }                    // add if absent
    ages.compute("Gus") { _, v -> (v ?: 0) + 1 }   // update
    ages.merge("Gus", 10) { old, new -> old + new }
    ages.computeIfAbsent("Hal") { 9 }
    println(ages["Gus"])
    ages.entries.removeIf { it.value < 10 }
    ages.keys.remove("Eve")
    ages.values.remove(41)
    for ((k, v) in ages) print("$k=$v ")
    println()
    ages.forEach { (k, v) -> if (v > 40) println("$k is over 40") }
    val iter = ages.iterator()
    while (iter.hasNext()) { if (iter.next().value > 45) iter.remove() }
    println(ages.keys)

    // ---- Iterators / ListIterator ----
    val it = mutableListOf(1, 2, 3).listIterator()
    while (it.hasNext()) { val v = it.next(); if (v == 2) it.set(20) }
    while (it.hasPrevious()) print("${it.previous()} ")
    println()

    // ---- Copy semantics ----
    val original = mutableListOf(1, 2)
    val alias = original                            // same object
    val copy = original.toMutableList()             // new list
    original.add(3)
    println("$alias $copy")

    // ---- Read-only view vs. mutable ----
    val view: List<Int> = original
    println(view is MutableList<*>)                 // true at runtime! it's only a view

    // ---- Collections utilities ----
    println(listOf(1, 2, 3).asSequence().map { it * 2 }.toList())
    println(java.util.Collections.max(listOf(4, 9, 2)))
    println(listOf(3, 1, 2).sorted().let { it.first() to it.last() })
    println(emptyList<Int>().sum())
    println(emptyList<Int>().maxOrNull())
    println(emptyList<Int>().firstOrNull())
    println(emptyList<Int>().average())
    println(listOf(1, 2, 3).ifEmpty { listOf(0) })
    println(emptyList<Int>().ifEmpty { listOf(0) })
    println(mapOf(1 to "a").ifEmpty { mapOf() })
    println(listOf(1, 2, 3, 4).chunked(2) { it.sum() })

    // ---- Sequences (lazy) ----
    val seq = sequenceOf(1, 2, 3, 4, 5, 6)
    println(seq.filter { it % 2 == 0 }.map { it * 10 }.toList())
    println(seq.take(2).toList())
    println(seq.first { it > 3 })
    println(sequence { yield(1); yield(2); yieldAll(listOf(3, 4)) }.toList())    // builder
    var calls = 0
    (1..100).asSequence().map { calls++; it }.filter { it > 2 }.first()
    println("lazy calls=$calls")
    println(generateSequence(2) { if (it < 100) it * it else null }.toList())     // ends when null
}
