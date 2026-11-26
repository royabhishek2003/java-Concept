
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

class Birthday {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your birthday (MM-DD): ");
        String birthday = sc.nextLine();

        LocalDate today = LocalDate.now();

        int month = Integer.parseInt(birthday.split("-")[0]);
        int day = Integer.parseInt(birthday.split("-")[1]);

        LocalDate nextBirthday = LocalDate.of(today.getYear(), month, day);

        if (nextBirthday.isBefore(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }
        long days = ChronoUnit.DAYS.between(today, nextBirthday);
        System.out.println("Days remaining until your birthday: " + days);

        sc.close();
    }
}
