package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class CalculatorTest {
    @Test
    public void testAdd_basic() {
        assertEquals(5.0, Calculator.add(2, 3), 1e-9);
    }
    @Test
    public void testDivide_byZero_throws() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.divide(1, 0));
    }
    @Test
    public void testMax_multipleValues() {
        assertEquals(10.0, Calculator.max(1, 10, 3), 1e-9);
    }
    @Test
    public void testMin_singleValue() {
        assertEquals(7.0, Calculator.min(7), 1e-9);
    }
    @Test
    public void testPercent() {
        assertEquals(50.0, Calculator.percent(200, 100), 1e-9);
    }
    @Test
    public void testPower_negativeExponent() {
        assertEquals(0.25, Calculator.power(2, -2), 1e-9);
    }
}

