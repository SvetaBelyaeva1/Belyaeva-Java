package com.example.calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void testAdd() {
        assertEquals(13.0, calc.add(10.0, 3.0));
        assertEquals(-2.0, calc.add(-5.0, 3.0));
    }

    @Test
    void testSubtract() {
        assertEquals(7.0, calc.subtract(10.0, 3.0));
        assertEquals(-8.0, calc.subtract(-5.0, 3.0));
    }

    @Test
    void testMultiply() {
        assertEquals(30.0, calc.multiply(10.0, 3.0));
        assertEquals(-15.0, calc.multiply(-5.0, 3.0));
    }

    @Test
    void testDivide() {
        assertEquals(2.5, calc.divide(10.0, 4.0), 1e-9);
        assertEquals(-2.5, calc.divide(-10.0, 4.0), 1e-9);
    }

    @Test
    void testDivideByZero() {
        ArithmeticException thrown = assertThrows(
            ArithmeticException.class,
            () -> calc.divide(10.0, 0.0)
        );
        assertTrue(thrown.getMessage().contains("zero"));
    }

    // Дополнительные сценарии
    @Test
    void testEdgeCases() {
        // С нулём
        assertEquals(123.45, calc.add( 123.45, 0.0));
        assertEquals(5.0, calc.add(5.0, 0.0));
        assertEquals(-5.0, calc.subtract(0.0, 5.0));

        // Умножение на ноль
        assertEquals(0.0, calc.multiply(123.45, 0.0), 1e-9);
        assertEquals(0.0, calc.multiply(0.0, -999.99), 1e-9);

        // Деление на 1
        assertEquals(42.0, calc.divide(42.0, 1.0),1e-9);
    }
}