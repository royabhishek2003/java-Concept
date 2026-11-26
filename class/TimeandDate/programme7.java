import java.time.LocalDate;

public class programme7 {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();

        int day = today.getDayOfWeek().getValue();

        int daysToAdd = 7 - day;

        if (daysToAdd == 0) {
            daysToAdd = 7;
        }
        
        LocalDate nextSunday = today.plusDays(daysToAdd);

        System.out.println("Today's date: " + today);
        System.out.println("Next Sunday: " + nextSunday);
    }
}