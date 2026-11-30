package learn

// TOPIC 3: Classes - constructors, data/sealed/enum/object, interfaces,
// delegation, companion objects, operator overloading

class Person(val name: String, var age: Int) {
    init {
        require(age >= 0) { "age must be >= 0" }
    }

    fun birthday() {
        age++
    }

    override fun toString() = "Person($name, $age)"
}

// data class: equals, hashCode, toString, copy and componentN generated for you
data class Point(val x: Int, val y: Int) {
    // Operator overloading: a + b calls plus()
    operator fun plus(other: Point) = Point(x + other.x, y + other.y)
}

enum class Level(val code: Int) {
    LOW(1), MEDIUM(2), HIGH(3)
}

// object: a singleton
object Logger {
    fun log(msg: String) = println("[LOG] $msg")
}

interface Shape {
    fun area(): Double

    // Interfaces can have default implementations
    fun describe() = "Shape with area ${"%.2f".format(area())}"
}

class Circle(val r: Double) : Shape {
    override fun area() = Math.PI * r * r
}

// sealed: a closed set of subtypes, so when() can be checked for exhaustiveness
sealed interface Expr
data class Num(val value: Int) : Expr
data class Add(val left: Expr, val right: Expr) : Expr
data class Mul(val left: Expr, val right: Expr) : Expr

fun eval(e: Expr): Int = when (e) {
    is Num -> e.value
    is Add -> eval(e.left) + eval(e.right)
    is Mul -> eval(e.left) * eval(e.right)
}

// Interface delegation: Service gets all Printer methods from the printer it receives
interface Printer {
    fun print(msg: String)
}

class ConsolePrinter : Printer {
    override fun print(msg: String) = println(msg)
}

class Service(printer: Printer) : Printer by printer

// Private constructor + companion object: a factory with its own state
class User private constructor(val id: Int) {
    companion object {
        private var nextId = 1
        fun create(): User = User(nextId++)
    }
}

fun classesDemo() {
    println("== Classes ==")

    val p = Person("Ann", 20)
    p.birthday()
    println(p)

    val a = Point(1, 2)
    val b = Point(3, 4)
    println(a + b)                 // operator overloading
    println(a.copy(y = 10))        // copy with one field changed
    println(a == Point(1, 2))      // structural equality
    val (x, y) = a                 // destructuring a data class
    println("x=$x y=$y")

    Level.entries.forEach { println("${it.name}=${it.code}") }

    Logger.log("singleton object")

    println(Circle(1.0).describe())

    val expr = Add(Num(2), Mul(Num(3), Num(4)))
    println("eval = ${eval(expr)}")

    Service(ConsolePrinter()).print("delegated printing")

    println(User.create().id to User.create().id)
}
