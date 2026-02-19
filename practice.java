import java.util.Scanner;

public class practice {
    public static String removeSpace(String s) {
        return s = s.trim().replaceAll("\\s+", " ");
    }

    public static String removeAllSpace(String s) {
        return s = s.trim().replaceAll("\\s+", "");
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

    public static boolean checkId(String bookID) {
        return removeAllSpace(bookID).matches("^LIB-\\d{4}-S$");
    }

    public static boolean checkISBN10(String isbn) {
        return removeAllSpace(isbn).matches("^\\d{10}$");
    }

    public static boolean checkYear(String yearStr) {
        if (!yearStr.matches("^\\d{4}$")) return false;

        int year = Integer.parseInt(yearStr);
        return year <= 2026;
    }

    public static String citation(String bookId, String title, String author, int year) {
        StringBuilder sb = new StringBuilder();

        return sb.append("[").append(bookId).append("]").append(" - ").append(title).append(" - ").append(author).append(" ").append("(").append(year).append(")").toString();
    }

    public static void main(String[] args) {
        String bookId = "  LIB-2 024-S";
        String isbn = "01  2345678 9 ";
        String titleRaw = " cầu trúc dữ liệu và giải thuật ";
        String authorRaw = " nguyen   văn a ";
        int year = 2026;

        String title = capitalizeEach(titleRaw);
        String author = capitalizeEach(authorRaw);

        System.out.println("---KET QUA---");
        if (checkId(bookId)) {
            System.out.println("Mã sach chuan: " + removeAllSpace(bookId));
        } else {
            System.out.println("Mã sach sai dinh dang!");
        }

        if (checkISBN10(isbn)) {
            System.out.println("ISBN-10: " + removeAllSpace(isbn));
        } else {
            System.out.println("ISBN sai dinh dang!");
        }

        if (checkYear(String.valueOf(year))) {
            System.out.println("Tên sách: " + title);
            System.out.println("Tác gia: " + author);
            System.out.println("Năm XB: " + year);
            System.out.println("Trích dẫn: " + citation(removeAllSpace(bookId), title, author,year));
        } else {
            System.out.println("Năm xuất bản sai!");
        }
    }
}
