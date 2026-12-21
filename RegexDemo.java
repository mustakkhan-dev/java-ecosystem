import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo {
    public static void main(String[] args) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        String[] emails = {"dev@example.com", "invalid-email", "java.user@domain.org"};

        for (String email : emails) {
            System.out.println(email + " -> " + (email.matches(emailRegex) ? "Valid" : "Invalid"));
        }

        String text = "Order IDs: #1024, #2048, and #4096.";
        Matcher matcher = Pattern.compile("#(\\d+)").matcher(text);
        System.out.print("Extracted IDs: ");
        while (matcher.find()) {
            System.out.print(matcher.group(1) + " ");
        }
        System.out.println();
    }
}
