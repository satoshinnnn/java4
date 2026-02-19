import java.util.Scanner;
public class bt2 {
    public static String removeSpace(String s) {
        return s = s.trim().replaceAll("\\s+", " ");
    }
    public static String findPos(String s) {
        s = removeSpace(s);
        if (s.contains("Kệ:")){
            int pivot = s.indexOf("Kệ:");
            int start = pivot + 3;
            int end = s.indexOf(",", start);
            String poske = s.substring(start,end).trim();
            return poske;
        }
        else {
            System.out.println("Input is invalid");
            return "";
        }
    }
    public static void main(String[] args) {
        String description = "Sách giáo khoa Toán lớp 12, Kệ:    A3-102, tình trạng mới";
        System.out.println("Vị trí tìm thấy: " + findPos(description));
        System.out.println("Mô tar mới: " + removeSpace(description));

    }
}
