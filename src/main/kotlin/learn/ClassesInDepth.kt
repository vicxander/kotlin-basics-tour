package learn

// TOPIC: Classes in depth - inheritance, abstract, properties, visibility, nested/inner,
// anonymous objects, init order, lateinit, companion, fun interface, operators, iterators

// ---- Inheritance: classes are final by default, 'open' allows subclassing ----
open class Animal(val name: String) {
    open val sound: String = "..."
    open fun speak(): String = "$name says $sound"
    protected fun secret() = "protected: visible to subclasses"
    override fun toString(): String = "Animal($name)"
}

class Dog(name: String) : Animal(name) {
    override val sound = "Woof"
    override fun speak(): String = super.speak() + "!"       // call the parent implementation
    fun reveal() = secret()
}

// ---- Abstract classes ----
abstract class Vehicle {
    abstract val wheels: Int
    abstract fun drive(): String
    fun info() = "${this::class.simpleName} with $wheels wheels: ${drive()}"   // concrete member
}

class Bike : Vehicle() {
    override val wheels = 2
    override fun drive() = "pedaling"
}

// ---- Interfaces with default implementation and properties ----
interface Walker {
    val legs: Int
    fun walk() = "walking on $legs legs"                      // default body
}

interface Swimmer {
    fun swim() = "swimming"
    fun walk() = "paddling"                                    // same name as Walker.walk -> must resolve
}

class Duck : Walker, Swimmer {
    override val legs = 2
    override fun walk() = super<Walker>.walk() + " and " + super<Swimmer>.walk()
}

// ---- Properties: getters, setters, backing field, computed ----
class Rectangle(var width: Int, var height: Int) {
    val area: Int get() = width * height                       // computed, no backing field
    var label: String = "rect"
        set(value) {                                            // custom setter
            field = value.trim().lowercase()                   // 'field' = backing field
        }
        get() = field.ifEmpty { "unnamed" }
    var positive: Int = 1
        private set                                             // public read, private write
    fun bump() { positive++ }
}

// ---- Init order: primary constructor -> property initializers and init blocks in order ----
class Order(val id: Int) {
    val first = println("1. property initializer").let { 1 }
    init { println("2. init block, id=$id") }
    val second = println("3. second property initializer").let { 2 }
    constructor(id: Int, tag: String) : this(id) {            // secondary constructor delegates to primary
        println("4. secondary constructor tag=$tag")
    }
}

// ---- lateinit / lazy / const / visibility ----
class Holder {
    lateinit var config: String                                 // initialize later; error if read first
    val isReady get() = ::config.isInitialized
    private val hidden = 1                                      // only inside the class
    internal val moduleWide = 2                                 // same module
    protected open val forChildren = 3                          // class + subclasses
    val everywhere = 4                                          // public (default)
    companion object {
        const val VERSION = "1.0"                               // compile-time constant
        fun create() = Holder()                                 // factory, like a static method
        @JvmStatic fun staticStyle() = "jvm static"
    }
}

// ---- Nested vs inner ----
class Outer(private val tag: String) {
    class Nested { fun hi() = "nested: no access to Outer instance" }
    inner class Inner { fun hi() = "inner: sees outer tag=$tag" }   // holds a reference to Outer
}

// ---- Data class extras ----
data class Item(val name: String, val price: Double, val qty: Int = 1)

// ---- Enum with members and interface ----
enum class Planet(val mass: Double, val label: String) {
    EARTH(5.97, "home") { override fun greet() = "Hello from Earth" },
    MARS(0.64, "red") { override fun greet() = "Hello from Mars" };
    abstract fun greet(): String
}

// ---- Fun interface (SAM): can be created with a lambda ----
fun interface Validator {
    fun check(s: String): Boolean
}

// ---- Operator overloading and iteration ----
data class Money(val cents: Int) : Comparable<Money> {
    operator fun plus(o: Money) = Money(cents + o.cents)
    operator fun minus(o: Money) = Money(cents - o.cents)
    operator fun times(n: Int) = Money(cents * n)
    operator fun unaryMinus() = Money(-cents)
    operator fun inc() = Money(cents + 1)
    override operator fun compareTo(other: Money) = cents.compareTo(other.cents)   // enables < > <= >=
}

class Countdown(private val from: Int) : Iterable<Int> {       // usable in a for loop
    override fun iterator(): Iterator<Int> = object : Iterator<Int> {
        var cur = from
        override fun hasNext() = cur > 0
        override fun next() = cur--
    }
}

class Matrix(private val data: MutableMap<Pair<Int, Int>, Int> = mutableMapOf()) {
    operator fun get(r: Int, c: Int) = data[r to c] ?: 0                   // m[1, 2]
    operator fun set(r: Int, c: Int, v: Int) { data[r to c] = v }          // m[1, 2] = 5
    operator fun contains(v: Int) = v in data.values                       // 5 in m
}

// ---- Generic class with companion + object expression ----
interface Clickable { fun click(): String }

// ---- Singleton and object expression ----
object Registry {
    private val items = mutableListOf<String>()
    fun register(s: String) = items.add(s)
    fun all(): List<String> = items
}

// ---- Value class (zero-cost wrapper) ----
@JvmInline
value class UserId(val raw: Int)

// ---- Sealed class (state machine) ----
sealed class State {
    data object Idle : State()                                  // data object: nice toString
    data class Running(val pct: Int) : State()
    data class Failed(val reason: String) : State()
}

fun render(s: State): String = when (s) {                       // exhaustive, no else
    State.Idle -> "idle"
    is State.Running -> "running ${s.pct}%"
    is State.Failed -> "failed: ${s.reason}"
}

fun classesInDepthDemo() {
    println("\n== Classes in depth ==")

    val dog = Dog("Rex")
    println("${dog.speak()} | ${dog.reveal()} | ${dog is Animal} | $dog")
    println(Bike().info())
    println(Duck().walk())

    val rect = Rectangle(3, 4)
    rect.label = "  BIG  "
    rect.bump()
    println("area=${rect.area} label='${rect.label}' positive=${rect.positive}")

    Order(1, "x")

    val h = Holder.create()
    println("ready before=${h.isReady}")
    h.config = "set"
    println("ready after=${h.isReady} ${Holder.VERSION} ${Holder.staticStyle()}")

    println(Outer.Nested().hi())
    println(Outer("T").Inner().hi())

    val item = Item("pen", 1.5)
    val copy = item.copy(qty = 10)
    val (name, price, qty) = copy
    println("$item $copy equal=${item == copy} $name $price $qty hash=${item.hashCode() == Item("pen", 1.5).hashCode()}")

    for (p in Planet.values()) println("${p.name} ordinal=${p.ordinal} mass=${p.mass} ${p.greet()}")
    println(Planet.valueOf("MARS").label)
    println(Planet.entries.map { it.name })                     // entries (preferred over values())
    println(runCatching { Planet.valueOf("PLUTO") }.isFailure)

    val notEmpty = Validator { it.isNotEmpty() }                // SAM conversion
    println("${notEmpty.check("")} ${notEmpty.check("x")}")

    // anonymous object implementing an interface
    val clickable = object : Clickable { override fun click() = "anonymous click" }
    println(clickable.click())
    // anonymous object with ad hoc members
    val point = object { val x = 1; val y = 2 }
    println("${point.x},${point.y}")

    var money = Money(100) + Money(50) * 2
    println("$money ${-money} ${money > Money(10)} ${++money}")
    println(Countdown(3).toList())
    for (n in Countdown(2)) print("n=$n ")
    println()
    val m = Matrix()
    m[1, 2] = 5
    println("${m[1, 2]} ${m[0, 0]} ${5 in m}")

    Registry.register("a")
    Registry.register("b")
    println(Registry.all())

    val uid = UserId(7)
    println("${uid.raw} $uid")

    listOf(State.Idle, State.Running(40), State.Failed("boom")).forEach { println(render(it)) }
    println(State.Idle)

    // class reference / reflection basics
    println(dog::class.simpleName)
    println(dog.javaClass.name)
    println(String::class.java.simpleName)
    println(Dog::class.supertypes)
}
