package lesson1;

public class Counter {
    int count;

    // Constructor initializes count to 0
    public Counter() {
        count = 0;
    }

    // Returns current value
    public int get() {
        return count;
    }

    // Increments count by 1
    public void incr() {
        count++;
    }
}