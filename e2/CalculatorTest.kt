import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class CalculatorTest {

    private val calculator = Calculator()

    @Test
    fun add_shouldReturnSum() {
        val result = calculator.add(2, 3)
        assertEquals(5, result)
    }

    @Test
    fun subtract_shouldReturnDifference() {
        val result = calculator.subtract(10, 4)
        assertEquals(6, result)
    }

    @Test
    fun multiply_shouldReturnProduct() {
        val result = calculator.multiply(3, 5)
        assertEquals(15, result)
    }

    @Test
    fun divide_shouldReturnQuotient() {
        val result = calculator.divide(10, 2)
        assertEquals(5, result)
    }

    @Test
    fun divide_shouldThrowExceptionWhenDivisorIsZero() {
        assertThrows<IllegalArgumentException> {
            calculator.divide(10, 0)
        }
    }
}
