import java.util.Scanner;

public class bt1 {
    public static String removeSpace(String s) {
        return s = s.trim().replaceAll("\\s+", " ");
    }
    public static String capitalizeEach(String s) {
        s = removeSpace(s);
        s = s.toLowerCase();

        String result = "";
        String words[] = s.split(" ");

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            String firstChar = word.substring(0,1).toUpperCase();
            String rest = word.substring(1).toLowerCase();

            result += firstChar + rest;

            if (i < words.length - 1) {
                result += " ";
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tên sách: ");
        String title = sc.nextLine();

        System.out.print("Nhập tác giả: ");
        String author = sc.nextLine();

        title = title.toUpperCase();
        author = capitalizeEach(author);

        System.out.println("Tên Sách: " + title + " - Tác Giả: " + author);
    }
}