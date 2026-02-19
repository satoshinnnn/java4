import java.util.regex.*;
public class bt4 {
    public static void main(String[] args) {
        String cardID = "TV202312345";

        String regex = "^[A-Z]{2}\\d{4}\\d{5}$";

        if (Pattern.matches(regex, cardID)) {
            System.out.println("Mã thẻ " +cardID + " hợp lệ!");
        } else {
            System.out.println("Mã thẻ không hợp lệ!");
        }
    }
}
