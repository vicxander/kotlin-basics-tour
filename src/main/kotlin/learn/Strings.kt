package learn

// TOPIC: Strings - concat, join, format, templates, searching, splitting, replacing,
// StringBuilder, comparison, conversion, regex

fun stringsDemo() {
    println("\n== Strings ==")

    val s = "Hello, Kotlin"

    // ---- Concatenation ----
    val a = "Hello"
    val b = "World"
    println(a + " " + b)                          // + operator
    println("$a $b")                              // template (preferred)
    println(a.plus(" ").plus(b))                  // plus() function
    println("${a.length} + ${b.length} = ${a.length + b.length}")   // expression in template
    println("Price: \$5")                          // escape the dollar sign
    var acc = "x"
    acc += "y"                                    // += creates a new String each time
    println(acc)
    println(listOf(a, b).joinToString(" "))       // concat via join
    println(a.repeat(3))                          // repeat

    // ---- Joining ----
    val words = listOf("red", "green", "blue")
    println(words.joinToString())                                              // red, green, blue
    println(words.joinToString(separator = "-"))                               // red-green-blue
    println(words.joinToString(separator = " | ", prefix = "<", postfix = ">"))
    println(words.joinToString(limit = 2, truncated = "..."))                   // red, green, ...
    println(words.joinToString { it.uppercase() })                              // transform each
    println(words.reduce { x, y -> "$x+$y" })                                   // manual join
    val sbJoin = StringBuilder()
    words.joinTo(sbJoin, separator = ";")                                       // join into a builder
    println(sbJoin)
    println(arrayOf(1, 2, 3).joinToString("") )                                 // arrays too
    println(String.format("%s", words.joinToString("/")))
    println(java.lang.String.join(",", words))                                  // Java's String.join

    // ---- Formatting ----
    println(String.format("%d items", 5))                       // integer
    println(String.format("%5d|%-5d|%05d", 42, 42, 42))         // width, left-align, zero-pad
    println(String.format("%.2f", 3.14159))                     // 2 decimals
    println(String.format("%8.3f|", 3.14159))                   // width + precision
    println(String.format("%,d", 1234567))                      // thousands separator
    println(String.format("%s is %d years", "Ann", 30))         // %s string
    println(String.format("%x %X %o %b", 255, 255, 8, true))    // hex, HEX, octal, boolean
    println(String.format("%e", 12345.678))                     // scientific
    println(String.format("%c", 'K'))                           // char
    println(String.format("%10s|%-10s|", "right", "left"))      // string padding
    println(String.format("%2\$s %1\$s", "world", "hello"))     // positional args
    println("%.1f%%".format(45.678))                            // extension form, %% = literal %
    println("%s-%s".format("a", "b"))
    println("pi=%.3f".format(Math.PI))
    println(3.14159.toBigDecimal().setScale(2, java.math.RoundingMode.HALF_UP))  // rounding

    // ---- Length, index, access ----
    println("length=${s.length} first=${s[0]} last=${s.last()} ${s.first()} ${s.get(1)}")
    println("indexOf=${s.indexOf("Kotlin")} lastIndexOf=${s.lastIndexOf('l')} notFound=${s.indexOf("zzz")}")
    println(s.getOrNull(100))                      // null instead of exception
    println(s.isEmpty() to "".isEmpty())
    println(" ".isBlank())                         // blank = empty or whitespace only
    println("".ifEmpty { "default" })
    val nn: String? = null; println(nn.isNullOrEmpty())
    println(nn.isNullOrBlank())

    // ---- Substring / slicing ----
    println(s.substring(7))                        // from index
    println(s.substring(0, 5))                     // [0, 5)
    println(s.substring(0..4))                     // with a range
    println(s.slice(0..4))
    println(s.take(5) + "|" + s.takeLast(6))
    println(s.drop(7) + "|" + s.dropLast(7))
    println(s.substringBefore(","))
    println(s.substringAfter(", "))
    println(s.substringBeforeLast("o"))
    println(s.substringAfterLast("o"))
    println(s.removePrefix("Hello, ").removeSuffix("lin"))
    println("[$s]".removeSurrounding("[", "]"))

    // ---- Case ----
    println("${s.uppercase()} ${s.lowercase()}")
    println("kotlin".replaceFirstChar { it.uppercase() })     // capitalize
    println("Kotlin".replaceFirstChar { it.lowercase() })     // decapitalize

    // ---- Trim / pad ----
    println("[${"  pad  ".trim()}] [${"  pad  ".trimStart()}] [${"  pad  ".trimEnd()}]")
    println("xxhixx".trim('x'))
    println("7".padStart(3, '0') + " " + "7".padEnd(3, '.') + "|")

    // ---- Search / test ----
    println(s.contains("Kotlin"))
    println(s.contains("kotlin", ignoreCase = true))
    println(s.startsWith("Hello") && s.endsWith("lin"))
    println(s.any { it.isDigit() })
    println(s.all { it.isLetter() || it == ',' || it == ' ' })
    println(s.count { it == 'o' })
    println(s.find { it.isUpperCase() })
    println(s.filter { it.isLetter() })
    println("abc123".filter { it.isDigit() })
    println("abc" in "xabcx")                      // 'in' uses contains

    // ---- Replace ----
    println(s.replace("Kotlin", "World"))
    println(s.replace('l', 'L'))
    println(s.replaceFirst("l", "_"))
    println("a1b22c333".replace(Regex("[0-9]+"), "#"))
    println("a-b-c".replace(Regex("-")) { "<${it.value}>" })      // lambda decides each replacement
    println("hello".map { it.uppercaseChar() }.joinToString(""))

    // ---- Split / lines / chars ----
    println("a,b,,c".split(","))                  // keeps empty strings
    println("a, b ;c".split(",", ";").map { it.trim() })
    println("a1b2c3".split(Regex("[0-9]")))
    println("a,b,c".split(",", limit = 2))
    println("line1\nline2\r\nline3".lines())
    println("hello world".split(" ").map { it.reversed() })
    println("hello".toList())                      // list of chars
    println("hello".toCharArray().sorted())
    println("hello".reversed())
    println("hello".toSet())                       // distinct chars
    println("hello".groupingBy { it }.eachCount())
    println("mississippi".toList().distinct().joinToString(""))
    println("a b  c".split(" ").filter { it.isNotEmpty() })
    println("hello world".chunked(4))
    println("abcdef".windowed(3, step = 2))
    println("one two".split(" ").zip(listOf(1, 2)))

    // ---- Comparison ----
    println("a" == "a")                           // structural equality (like Java equals)
    println("a".equals("A", ignoreCase = true))
    println("a" === "a")                           // referential equality (usually avoid)
    println("apple".compareTo("banana"))           // negative: apple < banana
    println("apple" < "banana")
    println("Apple".compareTo("apple", ignoreCase = true))
    println(listOf("b", "A", "c").sortedWith(String.CASE_INSENSITIVE_ORDER))

    // ---- Chars ----
    val ch = 'k'
    println("${ch.uppercaseChar()} ${ch.code} ${ch.isLetter()} ${'7'.isDigit()} ${'7'.digitToInt()} ${7.digitToChar()}")
    println(ch + 1)                                // Char + Int = Char
    println('z' - 'a')                             // Char - Char = Int
    println(' '.isWhitespace())
    println(Char(65))                              // code -> Char

    // ---- Conversion to/from numbers and others ----
    println("42".toInt() + "3.5".toDouble() + "7".toLong())
    println("abc".toIntOrNull())
    println("true".toBoolean())
    println("ff".toInt(16))                        // parse radix
    println(255.toString(2))                       // to binary string
    println(255.toString(16))
    println(42.toString().length)
    println(3.7.toString())
    println("3.5".toDoubleOrNull() ?: 0.0)
    println("12abc".toIntOrNull() ?: -1)
    println("hi".encodeToByteArray().toList())     // UTF-8 bytes
    println(String(charArrayOf('o', 'k')))
    println(charArrayOf('a', 'b').concatToString())
    println("abc".toByteArray().size)

    // ---- Multiline / raw strings ----
    val raw = """
        |Line 1
        |  Line 2 with "quotes" and \n not escaped
        |Cost: ${'$'}10
    """.trimMargin()                               // trimMargin uses | by default
    println(raw)
    val indented = """
            a
              b
    """.trimIndent()                               // removes the common indent
    println(indented)
    println("tab\tseparated\nnew line \"quoted\" back\\slash A")   // escapes

    // ---- StringBuilder (efficient for many appends) ----
    val sb = StringBuilder()
    sb.append("a").append(1).append(true).append('c')
    sb.insert(0, ">>")
    sb.appendLine()                                // append newline
    sb.append("end")
    sb.setCharAt(0, '<')
    println(sb.toString().replace("\n", "\\n"))
    println("len=${sb.length}")
    sb.deleteCharAt(0)
    sb.reverse()
    println(sb.toString().replace("\n", "\\n"))
    sb.clear()
    println(sb.isEmpty())
    val built = buildString {                       // DSL for StringBuilder
        append("built")
        append(' ')
        append(2024)
        appendLine("!")
    }
    print(built)

    // ---- Regex ----
    val phone = Regex("""(\d{3})-(\d{4})""")
    println(phone.matches("555-1234"))
    println(phone.containsMatchIn("call 555-1234 now"))
    val m = phone.find("call 555-1234 now")
    println("${m?.value} groups=${m?.groupValues} range=${m?.range}")
    println(phone.findAll("111-2222 and 333-4444").map { it.value }.toList())
    println("2024-06-15".matches(Regex("\\d{4}-\\d{2}-\\d{2}")))
    val (y, mo, d) = Regex("(\\d+)-(\\d+)-(\\d+)").matchEntire("2024-06-15")!!.destructured
    println("year=$y month=$mo day=$d")
    println("Hello World".replace(Regex("(\\w+) (\\w+)"), "$2 $1"))   // back references
    println("a1b2".split(Regex("\\d")))
    println(Regex.escape("1+1=2"))
    println("CamelCaseString".replace(Regex("([A-Z])"), " $1").trim())
}
