package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class MyNumberTest {
    @Test
    public void testParse_validDecimal() {
        MyNumber n = new MyNumber("42");
        assertEquals(42L, n.getValue());
    }
    @Test
    public void testParse_invalid_throws() {
        assertThrows(NumberFormatException.class, () -> new MyNumber("abc"));
    }
    @Test
    public void testToBinary_zero() {
        MyNumber n = new MyNumber(0);
        assertEquals("0", n.toBinary());
    }
    @Test
    public void testToHex_negative() {
        MyNumber n = new MyNumber(-255);
        assertEquals("-ff", n.toHex());
    }
    @Test
    public void testReadFrom_updatesValue() {
        MyNumber n = new MyNumber(1);
        n.readFrom("100");
        assertEquals(100L, n.getValue());
    }
}

