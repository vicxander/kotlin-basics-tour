package learn

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FunctionsTest {
    @Test
    fun gcdWorks() {
        assertEquals(12, gcd(48, 36))
    }

    @Test
    fun factorialWorks() {
        assertEquals(120L, factorial(5))
    }

    @Test
    fun greetUsesDefault() {
        assertEquals("Hello, Ann!", greet("Ann"))
    }

    @Test
    fun extensionFunctionWorks() {
        assertEquals("HI!", "hi".shout())
    }
}

class ClassesTest {
    @Test
    fun evaluatesExpressionTree() {
        assertEquals(14, eval(Add(Num(2), Mul(Num(3), Num(4)))))
    }

    @Test
    fun dataClassesAreEqualByValue() {
        assertEquals(Point(1, 2), Point(1, 2))
        assertFalse(Point(1, 2) == Point(2, 1))
    }
}

class ErrorHandlingTest {
    @Test
    fun parseAgeRejectsBadInput() {
        assertTrue(parseAge("x") is Outcome.Err)
        assertTrue(parseAge("30") is Outcome.Ok)
    }
}
