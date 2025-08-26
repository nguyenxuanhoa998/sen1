package lesson2;

public class ex2 {
    public static int searchFor(int[] a, int x) throws  Exception {
        if (a == null) {
            throw new NullPointerException("Array is null");
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] == x) {
                return i;
            }
        }
        throw new Exception("Value " + x + " not found");
    }
    public static int searchWhile(int[] a, int x) throws NullPointerException, Exception {
        // Xử lý trường hợp mảng là null
        if (a == null) {
            throw new NullPointerException();
        }

        // Vòng lặp vô hạn
        int i = 0;
        try {
            while (true) {
                if (a[i] == x) {
                    return i; // Tìm thấy x, trả về chỉ số
                }
                i++;
            }
        } catch (IndexOutOfBoundsException e) {
            // Ngoại lệ này được ném ra khi i vượt quá giới hạn mảng.
            // Điều này có nghĩa là x không được tìm thấy trong mảng.
            throw new Exception();
        }
    }
}
