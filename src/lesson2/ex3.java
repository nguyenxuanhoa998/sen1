package lesson2;

public class ex3 {
    public static int sumE(int[] a) {
        if (a.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        return sum;
    }

    public static int sumE2(int[] a) {
        if (a.length == 0) {
            throw new IllegalArgumentException("The arra can not be emtpy");
        }
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        return sum;
    }
}