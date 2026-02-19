import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class bt3 {
    public static long time(long start, long end) {
        return end - start;
    }

    public static void main(String[] args) {
        String[] transactions = {"BK001-20/01", "BK005-21/01", "BK099-22/01"};

        LocalDate today = LocalDate.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String time = today.format(fmt);

        //
        long startSB = System.currentTimeMillis();
        StringBuilder reportSB = new StringBuilder();
        reportSB.append("--- BAO CAO MUON SACH ---\n").append("Ngay tao: ").append(time).append("\n");
        for (String trans : transactions) {
            reportSB.append("Giao dich: ").append(trans).append("\n");
        }
        long endSB = System.currentTimeMillis();
        long timeSB = time(startSB, endSB);

       //
        long startS = System.currentTimeMillis();
        String reportS = "";
        reportS += "--- BAO CAO MUON SACH ---\n";
        reportS += "Ngay tao: " + time + "\n";
        for (String trans : transactions) {
            reportS += "Giao dich: " + trans + "\n";
        }
        long endS = System.currentTimeMillis();
        long timeS = time(startS, endS);

        System.out.println(reportSB);
        System.out.println("So thoi gian thuc thi voi StringBuilder: " + timeSB);
        System.out.println("So thoi gian thuc thi voi String " + timeS);
    }
}
