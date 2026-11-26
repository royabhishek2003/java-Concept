import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter start date (yyyy-mm-dd):");
        LocalDate startDate = LocalDate.parse(sc.nextLine());

        System.out.println("Enter end date (yyyy-mm-dd):");
        LocalDate endDate = LocalDate.parse(sc.nextLine());

        int weekends = 0;

        while (!startDate.isAfter(endDate)) {

            if (startDate.getDayOfWeek().getValue() == 6 ||
                startDate.getDayOfWeek().getValue() == 7) {

                weekends++;
            }

            startDate = startDate.plusDays(1);
        }

        System.out.println("Total weekend days: " + weekends);

        sc.close();
    }
}