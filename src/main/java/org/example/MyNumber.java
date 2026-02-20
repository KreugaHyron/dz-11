package org.example;
public class MyNumber {
    private long value;
    public MyNumber(long value) {
        this.value = value;
    }
    public MyNumber(String text) {
        this.value = Long.parseLong(text);
    }
    public long getValue() {
        return value;
    }
    public void setValue(long value) {
        this.value = value;
    }
    public void readFrom(String text) {
        this.value = Long.parseLong(text);
    }
    public String toBinary() {
        if (value == 0) return "0";
        if (value < 0) return "-" + Long.toBinaryString(-value);
        return Long.toBinaryString(value);
    }
    public String toOctal() {
        if (value == 0) return "0";
        if (value < 0) return "-" + Long.toOctalString(-value);
        return Long.toOctalString(value);
    }
    public String toHex() {
        if (value == 0) return "0";
        if (value < 0) return "-" + Long.toHexString(-value);
        return Long.toHexString(value);
    }
    @Override
    public String toString() {
        return Long.toString(value);
    }
}

