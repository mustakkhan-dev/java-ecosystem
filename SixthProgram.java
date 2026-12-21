import java.util.Scanner;

public class SixthProgram {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String input = sc.nextLine();

            String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            String reversed = new StringBuilder(cleaned).reverse().toString();
            boolean isPalindrome = cleaned.equals(reversed);

            int vowels = 0;
            int consonants = 0;
            for (char ch : input.toLowerCase().toCharArray()) {
                if (ch >= 'a' && ch <= 'z') {
                    if ("aeiou".indexOf(ch) != -1) vowels++;
                    else consonants++;
                }
            }

            System.out.println("Reversed: " + new StringBuilder(input).reverse());
            System.out.println("Palindrome: " + isPalindrome);
            System.out.println("Vowels: " + vowels + ", Consonants: " + consonants);
        }
    }
}
