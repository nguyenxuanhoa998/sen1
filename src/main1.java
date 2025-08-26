public class main1 {

    public static void main(String[] args) {

                Boolean result1 = test(5);
                Boolean result2 = test(0);
                Boolean result3 = test(-1);

                printResult(result1);
                printResult(result2);
                printResult(result3);
            }

            // Hàm test: trả về Boolean, có thể là true, false, hoặc null
            public static Boolean test(int n) {
                if (n > 0) {
                    return true;       // Giá trị hợp lệ
                } else if (n == 0) {
                    return false;      // Giá trị hợp lệ
                } else {
                    return null;       // “Không có giá trị”
                }
            }

            // Hàm helper để in kết quả
            public static void printResult(Boolean result) {
                if (result == null) {
                    System.out.println("Không có giá trị");
                } else {
                    System.out.println("Giá trị: " + result);
                }
            }
        }


