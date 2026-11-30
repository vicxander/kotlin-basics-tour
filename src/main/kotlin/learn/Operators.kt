package learn

import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.roundToInt
import kotlin.math.sqrt

// TOPIC: Types and operators - numbers, conversions, arithmetic, comparison, logical,
// bitwise, math, equality, Pair/Triple, Any/Unit/Nothing, type checks and casts

fun operatorsDemo() {
    println("\n== Types and operators ==")

    // ---- Number types ----
    val b: Byte = 127
    val sh: Short = 32_767
    val i: Int = 2_147_483_647
    val l: Long = 9_223_372_036_854_775_807L
    val f: Float = 3.14f
    val d: Double = 3.141592653589793
    val ub: UByte = 255u
    val ui: UInt = 4_000_000_000u
    println("$b $sh $i $l $f $d $ub $ui")
    println("hex=${0xFF} bin=${0b1010} sci=${1.5e3} long=${1L}")
    println("Int.MAX=${Int.MAX_VALUE} Int.MIN=${Int.MIN_VALUE} Long.MAX=${Long.MAX_VALUE}")
    println("Double.MAX=${Double.MAX_VALUE} NaN=${Double.NaN} inf=${Double.POSITIVE_INFINITY}")

    // ---- Explicit conversions (no implicit widening!) ----
    val smallInt = 42
    val asLong: Long = smallInt.toLong()
    println("${asLong} ${smallInt.toDouble()} ${3.99.toInt()} ${(-3.99).toInt()} ${300.toByte()} ${65.toChar()} ${'A'.code}")
    println(3.7.roundToIntSafe())

    // ---- Arithmetic ----
    println("${7 + 2} ${7 - 2} ${7 * 2} ${7 / 2} ${7 % 2} ${7 / 2.0}")    // integer division truncates
    println("${-7 / 2} ${-7 % 3} ${(-7).mod(3)} ${(-7).rem(3)}")           // % vs mod
    println("${7.div(2)} ${7.plus(2)} ${7.minus(2)} ${7.times(2)} ${7.unaryMinus()}")  // operators as functions
    println(Math.floorDiv(-7, 2))
    var x = 5
    x += 3; x -= 1; x *= 2; x /= 7; x %= 2        // compound assignment
    println("x=$x")
    var inc = 0
    println("${inc++} ${++inc} ${inc--} ${--inc}") // post/pre increment and decrement
    println(10.0 / 0)                              // Infinity (no exception for floating point)
    println(0.1 + 0.2)                             // floating point imprecision
    println(Int.MAX_VALUE + 1)                     // silent overflow -> negative
    println(runCatching { Math.addExact(Int.MAX_VALUE, 1) }.exceptionOrNull()?.message)   // checked overflow
    println(runCatching { 1 / 0 }.exceptionOrNull())                                    // ArithmeticException

    // ---- Math ----
    println("${abs(-3)} ${max(3, 9)} ${min(3, 9)} ${sqrt(16.0)} ${2.0.pow(10)} ${10 pow2 2}")
    println("${floor(3.7)} ${ceil(3.2)} ${round(3.5)} ${round(2.5)} ${3.456.toBigDecimal().setScale(1, java.math.RoundingMode.HALF_UP)}")
    println("${kotlin.math.PI} ${kotlin.math.E} ${kotlin.math.sin(0.0)} ${kotlin.math.ln(1.0)} ${kotlin.math.log10(1000.0)}")
    println("${5.coerceIn(1, 3)} ${(-5).coerceAtLeast(0)} ${50.coerceAtMost(10)} ${kotlin.math.sign(-4.0)}")
    println("${17.rem(5)} ${java.lang.Math.hypot(3.0, 4.0)} ${kotlin.math.truncate(-3.9)}")
    println("${Math.random() in 0.0..1.0}")
    println(maxOf(3, 8, 5))
    println(minOf(3, 8, 5))
    println(listOf(3, 8, 5).max())
    println(5.toBigInteger().pow(30))              // arbitrary precision
    println(java.math.BigDecimal("0.1").add(java.math.BigDecimal("0.2")))   // exact decimals

    // ---- Comparison ----
    println("${3 == 3} ${3 != 4} ${3 < 4} ${3 >= 4} ${3.compareTo(4)} ${"a".compareTo("b")}")
    println(5 in 1..10)
    println(5 !in 1..10)
    println(1.0 == 1.0f.toDouble())
    println(Double.NaN == Double.NaN)              // false!
    println(Double.NaN.isNaN())

    // ---- Logical ----
    val t = true
    val fl = false
    println("${t && fl} ${t || fl} ${!t} ${t xor fl} ${t and fl} ${t or fl}")
    // && and || short-circuit: right side is not evaluated if unnecessary
    fun noisy(): Boolean { println("  noisy() called"); return true }
    println(fl && noisy())
    println(t || noisy())

    // ---- Bitwise (infix functions, no symbols) ----
    val p = 0b1100
    val q = 0b1010
    println("and=${p and q} or=${p or q} xor=${p xor q} inv=${p.inv()} shl=${p shl 2} shr=${p shr 1} ushr=${-16 ushr 28}")
    println("bitCount=${p.countOneBits()} leadingZeros=${p.countLeadingZeroBits()} highest=${p.takeHighestOneBit()}")
    println(Integer.toBinaryString(p))

    // ---- Equality: == (structural) vs === (referential) ----
    val s1 = String(charArrayOf('h', 'i'))
    val s2 = String(charArrayOf('h', 'i'))
    println("${s1 == s2} ${s1 === s2}")
    val list1 = listOf(1, 2)
    val list2 = listOf(1, 2)
    println("${list1 == list2} ${list1 === list2}")
    data class P(val v: Int)
    println("${P(1) == P(1)} ${P(1) === P(1)}")

    // ---- Nullable operators ----
    val n: String? = null
    println(n?.length)                             // safe call -> null
    println(n?.length ?: -1)                       // elvis
    println(n.orEmpty().length)                    // orEmpty
    n?.let { println("not null: $it") }            // run only when non-null
    var z: Int? = null
    z = z ?: 10                                    // assign default if null
    z?.let { z = it + 1 }
    println(z)

    // ---- Any, Unit, Nothing ----
    val anything: Any = 42
    val unit: Unit = Unit
    println("$anything $unit ${anything::class.simpleName}")
    val boxed: Int? = 5
    println(boxed is Int)

    // ---- Type checks and casts ----
    val obj: Any = "text"
    println(obj is String)
    println(obj !is Int)
    val asStr = obj as String                      // throws ClassCastException when wrong
    val asInt = obj as? Int                        // safe cast: null when wrong
    println("$asStr $asInt")
    println(runCatching { obj as Int }.exceptionOrNull()?.javaClass?.simpleName)
    when (obj) {
        is Int -> println("int")
        is String -> println("string of ${obj.length}")   // smart cast
        else -> println("other")
    }

    // ---- Pair and Triple ----
    val pair = Pair("a", 1)
    val pair2 = "b" to 2
    val triple = Triple(1, "two", 3.0)
    println("$pair ${pair.first} ${pair.second} $pair2 ${pair2.toList()} $triple ${triple.third}")
    val (pn, pv) = pair
    val (t1, t2, t3) = triple
    println("$pn $pv $t1 $t2 $t3")
    println(pair.copy(second = 99))

    // ---- Ranges and progressions as types ----
    val range: IntRange = 1..5
    val prog: IntProgression = 10 downTo 0 step 2
    println("$range ${range.sum()} ${prog.toList()} ${(1.0..2.0).contains(1.5)} ${"c" in "a".."e"}")

    // ---- Operator precedence (use parentheses to be clear) ----
    println(2 + 3 * 4)
    println((2 + 3) * 4)
    println(10 - 4 - 3)
    println(2 + 3 shl 1)                           // infix functions bind LOOSER than + and *

    // ---- Constants ----
    println("$GREETING $MAX_USERS")

    // ---- Type aliases ----
    val handler: ClickHandler = { println("clicked $it") }
    handler("button")
    val lookup: UserMap = mutableMapOf(1 to "Ann")
    println(lookup)

    // ---- Overflow-safe unsigned and numeric helpers ----
    println(250u.toUByte() + 10u.toUByte())
    println(1_000_000.toString().reversed().chunked(3).joinToString(",").reversed())
    println(Int.MAX_VALUE.toLong() + 1)
    println(7.isPrimeNaive())
    println(10.toString(2))
    println("%08.3f".format(3.14159))
}

// top-level constants (compile-time, only primitives and String)
const val GREETING = "hello"
const val MAX_USERS = 100

// type aliases give existing types a new name
typealias ClickHandler = (String) -> Unit
typealias UserMap = MutableMap<Int, String>

private infix fun Int.pow2(e: Int): Int = this.toDouble().pow(e).toInt()
private fun Double.roundToIntSafe(): Int = this.roundToInt()
private fun Int.isPrimeNaive(): Boolean = this > 1 && (2..sqrt(this.toDouble()).toInt()).none { this % it == 0 }
