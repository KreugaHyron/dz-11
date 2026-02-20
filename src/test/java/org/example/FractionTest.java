package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class FractionTest {
    @Test
    public void testAdd_simple() {
        Fraction a = new Fraction(1, 2);
        Fraction b = new Fraction(1, 3);
        assertEquals(new Fraction(5, 6), a.add(b));
    }
    @Test
    public void testSubtract_negativeResult() {
        Fraction a = new Fraction(1, 3);
        Fraction b = new Fraction(2, 3);
        assertEquals(new Fraction(-1, 3), a.subtract(b));
    }
    @Test
    public void testMultiply_zero() {
        Fraction a = new Fraction(3, 4);
        Fraction zero = new Fraction(0, 1);
        assertEquals(zero, a.multiply(zero));
    }
    @Test
    public void testDivide_normal() {
        Fraction a = new Fraction(3, 4);
        Fraction b = new Fraction(3, 2);
        assertEquals(new Fraction(1, 2), a.divide(b));
    }
    @Test
    public void testDivide_byZero_throws() {
        Fraction a = new Fraction(1, 2);
        Fraction zero = new Fraction(0, 1);
        assertThrows(ArithmeticException.class, () -> a.divide(zero));
    }
    @Test
    public void testReduce_and_normalization() {
        assertEquals(new Fraction(1, 2), new Fraction(-2, -4));
        assertEquals(new Fraction(0, 1), new Fraction(0, 5));
        assertEquals(new Fraction(-1, 2), new Fraction(1, -2));
    }
}

