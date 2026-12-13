package learn

// How to declare a val of different types.
//
//   val name: Type = value      // type written out
//   val name = value            // type inferred, same thing
//
// val = the name can't be reassigned. var = it can.
// A val holding a MutableList/MutableMap can still have its CONTENTS changed.

enum class Size { SMALL, MEDIUM, LARGE }

// const val: a compile-time constant (top level or inside an object, basic types and String only)
const val SHOP_NAME = "Kiosk"

fun declarationsDemo() {
    // ---- Basic types ----
    val count: Int = 10
    val big: Long = 10_000_000_000L
    val price: Double = 2.50
    val ratio: Float = 0.5f
    val isOpen: Boolean = true
    val grade: Char = 'A'
    val title: String = "My $SHOP_NAME"

    // ---- Nullable (may hold null) ----
    val nickname: String? = null
    val discount: Double? = 0.10

    // ---- Arrays (fixed size) ----
    val numbers: IntArray = intArrayOf(1, 2, 3)
    val names: Array<String> = arrayOf("Tea", "Coffee")
    val zeros: IntArray = IntArray(3)                      // [0, 0, 0]

    // ---- List (ordered) ----
    val fruits: List<String> = listOf("apple", "banana")   // read-only
    val cart: MutableList<String> = mutableListOf()        // empty, needs the type
    val scores = ArrayList<Int>()

    // ---- Set (no duplicates) ----
    val tags: Set<String> = setOf("hot", "cold", "hot")    // [hot, cold]
    val seen: MutableSet<Int> = mutableSetOf()

    // ---- Map (key -> value) ----
    val stock: Map<String, Int> = mapOf("Tea" to 5, "Coffee" to 3)
    val menu: MutableMap<String, Double> = mutableMapOf()
    val cache = HashMap<Int, String>()

    // ---- Nested collections ----
    val grid: List<List<Int>> = listOf(listOf(1, 2), listOf(3, 4))
    val rows: MutableList<Map<String, Any>> = mutableListOf()
    val groups: MutableMap<String, MutableList<String>> = mutableMapOf()

    // ---- Pair and Triple ----
    val pair: Pair<String, Int> = "Tea" to 5
    val triple: Triple<String, Int, Double> = Triple("Tea", 5, 2.50)

    // ---- Your own classes (Item is in ClassesInDepth.kt) ----
    val tea: Item = Item("Tea", 2.50)                      // qty uses its default, 1
    val coffee = Item(name = "Coffee", price = 3.00, qty = 2)
    val items: List<Item> = listOf(tea, coffee)
    val itemsByName: MutableMap<String, Item> = mutableMapOf()
    val size: Size = Size.MEDIUM

    // ---- Functions, ranges, builders ----
    val double: (Int) -> Int = { it * 2 }
    val add = { a: Int, b: Int -> a + b }
    val oneToFive: IntRange = 1..5
    val builder: StringBuilder = StringBuilder()
    val lazyTotal: Double by lazy { items.sumOf { it.price * it.qty } }  // computed on first use

    // ---- Adding to the mutable ones ----
    cart.add("Tea")
    scores.add(90)
    seen.add(1)
    menu["Tea"] = 2.50
    cache[1] = "one"
    rows.add(mapOf("name" to "Tea", "price" to 2.50))
    groups.getOrPut("drinks") { mutableListOf() }.add("Tea")
    itemsByName[tea.name] = tea
    builder.append("Hello")

    // ---- Print them ----
    println("$count $big $price $ratio $isOpen $grade $title")
    println("$nickname ${nickname?.length ?: 0} $discount")
    println("${numbers.contentToString()} ${names.contentToString()} ${zeros.contentToString()}")
    println("$fruits $cart $scores")
    println("$tags $seen")
    println("$stock $menu $cache")
    println("$grid $rows $groups")
    println("$pair $triple")
    println("$items $itemsByName $size")
    println("${double(4)} ${add(2, 3)} ${oneToFive.toList()} $builder $lazyTotal")
}
