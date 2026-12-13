# kotlin-basics-tour

A plain Kotlin (JVM) project that walks through the core language features.
No Android yet, so you can focus on the language.

## Run it

1. In Android Studio: **File > Open** and select this `kotlin-basics-tour` folder.
2. Wait for Gradle sync to finish.
3. Open `src/main/kotlin/learn/Main.kt` and click the green **Run** arrow.
4. Read the output, then open each topic file and compare the code to the output.

Run the tests: open `src/test/kotlin/learn/FunctionsTest.kt` and click the green arrow next to the class, or run `./gradlew test` in the terminal.

## Learning order

| File | Topics |
|---|---|
| `Basics.kt` | `val`/`var`, types, string templates, null safety, `if`/`when` as expressions, loops, labels |
| `Declarations.kt` | `val` declarations for basic types, nullable, arrays, list/set/map, nested collections, `Pair`/`Triple`, your own classes, lambdas, `lazy`, `const` |
| `ControlFlow.kt` | `if`/`else`, `when` (Kotlin's `switch`) in all its forms, `for`, `while`, `do..while`, `break`/`continue`, labels, ranges, `repeat` |
| `Strings.kt` | concat, `joinToString`, `String.format`/`%` formatting, substring, split, replace, trim/pad, `StringBuilder`, `buildString`, raw strings, `Char`, regex |
| `Operators.kt` | number types, conversions, arithmetic, bitwise, logical, math, `==` vs `===`, casts, `Pair`/`Triple`, `const`, `typealias` |
| `AllOperators.kt` | every Kotlin operator with a sample each (arithmetic, `++`/`--`, compound assignment, comparison, `===`, logical, infix bit ops, ranges, `?.`/`?:`/`!!`, `is`/`as`, `::`), plus custom overloads for `+ - * / % ++ [] () ..` and `+=` |
| `Functions.kt` | default/named args, varargs, lambdas, higher-order functions, extensions, `inline`/`reified`, `tailrec`, scope functions |
| `Classes.kt` | classes, `init`, data classes, enums, `object`, interfaces, sealed types, delegation, companion objects, operator overloading |
| `ClassesInDepth.kt` | inheritance, `abstract`, getters/setters, init order, `lateinit`, visibility, nested/inner, anonymous objects, `fun interface`, operator overloading, iterators, `data object` |
| `Collections.kt` | list/set/map, filter/map/fold, `groupBy`, destructuring, sequences |
| `CollectionsInDepth.kt` | arrays, creating/mutating collections, sorting, searching, set ops, map ops, iterators, sequences |
| `Misc.kt` | scope functions, `Random`, `java.time`, file I/O, input, `Result`, `require`/`check`, annotations, function references, closures, `Comparable` |
| `Generics.kt` | type parameters, bounds, `where`, `out`/`in` variance, star projection |
| `Advanced.kt` | `lazy`, `observable`, custom delegates, DSL builders, infix, `invoke`/`get`, value classes |
| `Coroutines.kt` | `suspend`, `async`/`await`, `launch`, `coroutineScope`, `Flow` |
| `ErrorHandling.kt` | exceptions, `runCatching`, sealed result types, `Nothing`, `use` |

## Exercises (do these before moving on)

1. Write a sealed `Command` type with `Increment`, `Decrement`, and `Reset` cases, and a function that applies a list of commands to an `Int` using `when`.
2. Add a `Stack<T>` generic class with `push`, `pop` (returns `T?`), and `peek`.
3. In `Collections.kt`, find the 3 longest words in a sentence using only collection functions.
4. In `Coroutines.kt`, change `fetchUser` to fail for id 2. Use `try`/`catch` inside `async` or `runCatching`.
5. Write a `Temperature` value class that rejects values below absolute zero (-273.15).
6. Write a test for each exercise in `src/test/kotlin/learn/`.

## References

Official documentation:

- [Kotlin docs home](https://kotlinlang.org/docs/home.html)
- [Basic syntax](https://kotlinlang.org/docs/basic-syntax.html)
- [Control flow](https://kotlinlang.org/docs/control-flow.html)
- [Null safety](https://kotlinlang.org/docs/null-safety.html)
- [Strings](https://kotlinlang.org/docs/strings.html)
- [Classes](https://kotlinlang.org/docs/classes.html)
- [Operator overloading](https://kotlinlang.org/docs/operator-overloading.html)
- [Functions](https://kotlinlang.org/docs/functions.html)
- [Scope functions](https://kotlinlang.org/docs/scope-functions.html)
- [Generics](https://kotlinlang.org/docs/generics.html)
- [Ranges](https://kotlinlang.org/docs/ranges.html)
- [Collections overview](https://kotlinlang.org/docs/collections-overview.html)
- [Sequences](https://kotlinlang.org/docs/sequences.html)
- [Exceptions](https://kotlinlang.org/docs/exceptions.html)
- [Coroutines overview](https://kotlinlang.org/docs/coroutines-overview.html)
- [Standard library API reference](https://kotlinlang.org/api/latest/jvm/stdlib/)

Practice:

- [Kotlin Playground](https://play.kotlinlang.org/): run Kotlin in the browser, no setup needed.
- [Kotlin Koans](https://play.kotlinlang.org/koans): guided exercises with tests.

WebAssembly target (used in the Kotlin/Wasm notes):

- [Kotlin/Wasm overview](https://kotlinlang.org/docs/wasm-overview.html)
