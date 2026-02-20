package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
public class IntSet {
    private final List<Integer> data = new ArrayList<>();
    public IntSet() {}
    public IntSet(int[] values) {
        if (values != null) {
            for (int v : values) data.add(v);
        }
    }
    public void add(int value) {
        data.add(value);
    }
    public int sum() {
        int s = 0;
        for (int v : data) s += v;
        return s;
    }
    public double average() {
        if (data.isEmpty()) throw new IllegalStateException("Cannot compute average of empty set");
        return (double) sum() / data.size();
    }
    public int max() {
        if (data.isEmpty()) throw new NoSuchElementException("Empty set");
        int m = data.get(0);
        for (int v : data) if (v > m) m = v;
        return m;
    }
    public int min() {
        if (data.isEmpty()) throw new NoSuchElementException("Empty set");
        int m = data.get(0);
        for (int v : data) if (v < m) m = v;
        return m;
    }
    public int size() {
        return data.size();
    }
    public boolean isEmpty() {
        return data.isEmpty();
    }
    public int[] toArray() {
        int[] arr = new int[data.size()];
        for (int i = 0; i < arr.length; i++) arr[i] = data.get(i);
        return arr;
    }
}

