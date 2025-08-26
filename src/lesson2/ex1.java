package lesson2;
import java.io.*;

public class ex1 {
    String path;

    public ex1(String path) {
        this.path = path;
    }

    public String toShortVersion() throws IOException {
        StringBuilder sb = new StringBuilder();
        FileReader fr = new FileReader(path);
        BufferedReader br = new BufferedReader(fr);
        String line;

        while ((line = br.readLine()) !=
                null) {
            // Thay tất cả khoảng trắng liên tiếp bằng 1 dấu cách


            line = line.replaceAll("\\s", " ");
            sb.append(line).append("\n");
        }

        br.close(); // Đóng BufferedReader sau khi đọc xong tất cả các dòng
        return sb.toString();
    }

    public static void main(String[] args) {
        ex1 fr = new ex1("C:\\Users\\Admin\\IdeaProjects\\SE\\src\\lesson2\\hehe.txt");
        try {
            System.out.println(fr.toShortVersion());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
