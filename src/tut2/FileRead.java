package tut2;

import java.io.*;

public class FileRead {
    String path;

    public FileRead(String path) {
        this.path = path;
    }

    public String toShortVersion() throws IOException {
        StringBuilder sb = new StringBuilder();
        FileReader fr = new FileReader(path);
        BufferedReader br = new BufferedReader(fr);
        String line;
        while ((line = br.readLine()) != null) {
            char[] arr = line.toCharArray();
            for (int i = 0; i < line.length(); i++) {
                if (arr[i] != ' ') {
                    sb.append(arr[i]);
                }

            }
            sb.append("\n");
        }
        br.close();
        return sb.toString();

    }

    public static void main(String[] args) {
        FileRead fr = new FileRead("C:\\Users\\Admin\\IdeaProjects\\SE\\src\\lesson2\\hehe.txt");
        try {
            System.out.println(fr.toShortVersion());
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

}