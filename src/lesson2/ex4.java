package lesson2;

import java.util.Arrays;

public class ex4 {

    public static int[] combine(int[] a, int[] b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Arrays cannot be null");
        }

        int sum = 0;
        for (int j = 0; j < b.length; j++) {
            sum += b[j];
        }

        int[] pow = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            pow[i] = (int) Math.pow(a[i], sum);
        }

        return pow;
    }

    public static void main(String[] args) {
        int[] arr1 = {2, 3};
        int[] arr2 = {1, 2};

        int[] pow = combine(arr1, arr2);

        // In ra kết quả
        System.out.println(Arrays.toString(pow));
    }
}
