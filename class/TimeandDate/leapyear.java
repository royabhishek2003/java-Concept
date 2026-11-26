
import java.util.Scanner;
import java.time.LocalDate;
import java.time.Year;

class leapyear {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter date (YYYY-MM-DD): ");
        // String date = sc.nextLine();
        LocalDate d1= LocalDate.of(2024,1,1);
        // LocalDate d = LocalDate.parse(date);

        if (d1.isLeapYear()) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }

        sc.close();
    }
}
