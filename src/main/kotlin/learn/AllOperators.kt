package learn

// TOPIC: Every Kotlin operator, with a sample for each.
//
// Operators are shortcuts for functions. For example, a + b calls a.plus(b).
// Only operators with a fixed name (listed in the last section) can be overloaded
// on your own classes by declaring a function with the `operator` modifier.

// ---- A class that overloads many operators ----
data class Vec(val x: Int, val y: Int) {
    operator fun plus(o: Vec) = Vec(x + o.x, y + o.y)                 // a + b
    operator fun minus(o: Vec) = Vec(x - o.x, y - o.y)                // a - b
    operator fun times(k: Int) = Vec(x * k, y * k)                    // a * k
    operator fun div(k: Int) = Vec(x / k, y / k)                      // a / k
    operator fun rem(k: Int) = Vec(x % k, y % k)                      // a % k
    operator fun unaryMinus() = Vec(-x, -y)                           // -a
    operator fun unaryPlus() = this                                   // +a
    operator fun not() = Vec(y, x)                                    // !a (custom meaning: swap)
    operator fun inc() = Vec(x + 1, y + 1)                            // a++ and ++a
    operator fun dec() = Vec(x - 1, y - 1)                            // a-- and --a
    operator fun get(i: Int) = if (i == 0) x else y                   // a[i]
    operator fun contains(v: Int) = v == x || v == y                  // v in a
    operator fun compareTo(o: Vec) =                                  // <, >, <=, >=
        (x * x + y * y).compareTo(o.x * o.x + o.y * o.y)
    operator fun invoke(scale: Int) = Vec(x * scale, y * scale)      // a(2)
}

// ---- Overloads += and set (a[i] = v) ----
class Bag {
    val items = mutableListOf<Int>()
    operator fun plusAssign(x: Int) { items.add(x) }                  // bag += 1
    operator fun set(i: Int, v: Int) { items[i] = v }                 // bag[0] = 9
}

// ---- Overloads .. (rangeTo) ----
class Span(private val start: Int) {
    operator fun rangeTo(end: Int) = start..end                       // Span(2)..5
}

fun allOperatorsDemo() {
    println("\n== All operators ==")

    // ---- 1. Arithmetic: + - * / % ----
    val a = 17
    val b = 5
    println("a + b = ${a + b}, a - b = ${a - b}, a * b = ${a * b}")
    println("a / b = ${a / b} (integer division), a % b = ${a % b} (remainder)")
    println("7.0 / 2 = ${7.0 / 2}, 7.5 % 2 = ${7.5 % 2}")

    // ---- 2. Unary: + - ! ----
    val n = 5
    println("-n=${-n} +n=${+n} !(n>3)=${!(n > 3)}")

    // ---- 3. Increment and decrement: ++ -- (post and pre) ----
    var k = 5
    println("k++ gives ${k++}, now $k")
    println("++k gives ${++k}, now $k")
    println("k-- gives ${k--}, now $k")
    println("--k gives ${--k}, now $k")

    // ---- 4. Assignment: = += -= *= /= %= ----
    var c = 10
    c += 5          // 15
    c -= 3          // 12
    c *= 2          // 24
    c /= 4          // 6
    c %= 4          // 2
    println("c after compound assignments = $c")
    var text = "Hi"
    text += "!"     // String concatenation with +=
    println(text)

    // ---- 5. Comparison: == != < > <= >= ----
    println("a==b ${a == b}, a!=b ${a != b}, a>b ${a > b}, a<b ${a < b}, a>=17 ${a >= 17}, a<=16 ${a <= 16}")
    println("1.0 == 1.0 is ${1.0 == 1.0}")
    println("\"kotlin\" compareTo \"java\" = ${"kotlin".compareTo("java")}")

    // ---- 6. Identity: === !== (same object in memory) ----
    val list1 = listOf(1, 2)
    val list2 = listOf(1, 2)
    println("list1 == list2: ${list1 == list2}, list1 === list2: ${list1 === list2}")
    println("list1 !== list2: ${list1 !== list2}")

    // ---- 7. Logical: && || ! (short-circuit) ----
    val t = true
    val f = false
    println("t&&f=${t && f}, t||f=${t || f}, !t=${!t}")

    // ---- 8. Infix bit operators: and or xor inv shl shr ushr ----
    println("12 and 10 = ${12 and 10}")
    println("12 or 10 = ${12 or 10}")
    println("12 xor 10 = ${12 xor 10}")
    println("12 shl 1 = ${12 shl 1}, 12 shr 1 = ${12 shr 1}, -12 ushr 28 = ${-12 ushr 28}")
    println("12.inv() = ${12.inv()}")

    // ---- 9. Range and membership: .. ..< downTo step in !in ----
    println("5 in 1..10 is ${5 in 1..10}, 5 !in 1..10 is ${5 !in 1..10}")
    println("1..5 = ${(1..5).toList()}, 1..<5 = ${(1..<5).toList()}")
    println("5 downTo 1 = ${(5 downTo 1).toList()}, 1..10 step 3 = ${(1..10 step 3).toList()}")
    println("custom Span(2)..5 = ${(Span(2)..5).toList()}")

    // ---- 10. Null safety: ?. ?: !! and nullable type ? ----
    val maybe: String? = null
    val present: String? = "ok"
    println("maybe?.length = ${maybe?.length}")
    println("maybe?.length ?: 0 = ${maybe?.length ?: 0}")
    println("present!!.length = ${present!!.length}")
    var z: Int? = null
    z = z ?: 42                       // elvis assignment: use 42 when null
    println("z = $z")

    // ---- 11. Type checks and casts: is !is as as? ----
    val any: Any = "text"
    println("any is String: ${any is String}, any !is Int: ${any !is Int}")
    println("(any as String).length = ${(any as String).length}")
    println("any as? Int = ${any as? Int}")   // null instead of an exception

    // ---- 12. Callable reference: :: ----
    val lengthOf = String::length
    println("String::length on \"four\" = ${lengthOf("four")}")

    // ---- 13. Indexing and invoke: [] and () ----
    val v = Vec(3, 4)
    println("v[0] = ${v[0]}, v[1] = ${v[1]}")
    println("v(10) = ${v(10)}")
    println("2 in v = ${2 in v}")

    // ---- 14. Overloaded arithmetic on a custom class ----
    println("v + Vec(1,1) = ${v + Vec(1, 1)}")
    println("v - Vec(1,1) = ${v - Vec(1, 1)}")
    println("v * 2 = ${v * 2}, v / 2 = ${v / 2}, v % 2 = ${v % 2}")
    println("-v = ${-v}, +v = ${+v}, !v = ${!v}")
    println("v > Vec(0,0) is ${v > Vec(0, 0)}, v < Vec(1,1) is ${v < Vec(1, 1)}")
    var w = Vec(0, 0)
    w++                                // calls inc()
    println("w after w++ = $w")

    // ---- 15. Overloaded += and set on a custom class ----
    val bag = Bag()
    bag += 1
    bag += 2
    bag[0] = 9
    println("bag.items = ${bag.items}")

    // ---- Operators that are NOT overloadable ----
    // =    assignment (a statement, not an expression)
    // .    member access        ?.  safe call     ::  reference
    // ->   lambda arrow         ?   nullable type  ..  is also a range (overloadable via rangeTo)
    // &&  ||  !  are not overloadable; use the boolean operators instead
    // ===  !==  are not overloadable
}
