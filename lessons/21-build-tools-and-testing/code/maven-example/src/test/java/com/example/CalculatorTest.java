package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculatorTest {
    private Calculator calc;

    @BeforeEach
    void setUp() { calc = new Calculator(); }

    @Test
    void addsTwoNumbers() { assertEquals(5, calc.add(2, 3)); }

    @Test
    void divideByZeroThrows() {
        var ex = assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
        assertEquals("Cannot divide by zero", ex.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"2,true", "17,true", "18,false", "1,false", "0,false"})
    void detectsPrimes(int n, boolean expected) { assertEquals(expected, calc.isPrime(n)); }
}
