import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class DateTimeApiDemo {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate javaBirth = LocalDate.of(1995, 5, 23);
        Period age = Period.between(javaBirth, today);

        System.out.println("Today: " + today);
        System.out.printf("Java age: %d years, %d months, %d days%n",
                age.getYears(), age.getMonths(), age.getDays());

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime later = now.plusHours(5).plusMinutes(30);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.println("Now:   " + now.format(fmt));
        System.out.println("Later: " + later.format(fmt));
        System.out.println("Duration minutes: " + Duration.between(now, later).toMinutes());
    }
}
