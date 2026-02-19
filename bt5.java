import java.io.*;
import java.util.regex.*;

public class bt5 {
    public static void main(String[] args) {

        String regex = "(\\d{4}-\\d{2}-\\d{2})\\s*\\|\\s*User:\\s*([A-Za-z0-9_]+)\\s*\\|\\s*Action:\\s*(BORROW|RETURN)\\s*\\|\\s*BookID:\\s*(BK\\d+)";
        Pattern pattern = Pattern.compile(regex);

        int borrowCount = 0;
        int returnCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("src/log.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);

                if (matcher.matches()) {
                    String date = matcher.group(1);
                    String user = matcher.group(2);
                    String action = matcher.group(3);
                    String bookID = matcher.group(4);

                    System.out.println("Ngày: " + date);
                    System.out.println("Người dùng: " + user);
                    System.out.println("Hành động: " + action);
                    System.out.println("Mã sách: " + bookID);
                    System.out.println("--------------------------");

                    if (action.equals("BORROW")) borrowCount++;
                    else if (action.equals("RETURN")) returnCount++;
                }
            }

            System.out.println("Tổng BORROW: " + borrowCount);
            System.out.println("Tổng RETURN: " + returnCount);

        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }
}
