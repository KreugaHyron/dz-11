package org.example;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;
public class IntSetTest {
    @Test
    public void testSum_emptyIsZero() {
        IntSet s = new IntSet();
        assertEquals(0, s.sum());
    }
    @Test
    public void testAverage_nonEmpty() {
        IntSet s = new IntSet(new int[]{2, 4, 6});
        assertEquals(4.0, s.average(), 1e-9);
    }
    @Test
    public void testMaxMin_single() {
        IntSet s = new IntSet();
        s.add(5);
        assertEquals(5, s.max());
        assertEquals(5, s.min());
    }
    @Test
    public void testAdd_and_size() {
        IntSet s = new IntSet();
        s.add(1);
        s.add(2);
        s.add(3);
        assertEquals(3, s.size());
    }
    @Test
    public void testMax_empty_throws() {
        IntSet s = new IntSet();
        assertThrows(NoSuchElementException.class, s::max);
    }
}

