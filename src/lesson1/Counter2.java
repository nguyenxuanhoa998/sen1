package lesson1;

public class Counter2 extends Counter{
    public Counter2() {
        super();
    }

    // Override incr() -> double the current value instead of +1
    @Override
    public void incr() {
        count = count * 2;
    }
}
