import java.util.Scanner;

public class ThirdProgram {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter three integers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            int largest = a;
            if (b > largest) largest = b;
            if (c > largest) largest = c;

            System.out.println("Largest: " + largest);
            System.out.println(a + " is " + (a % 2 == 0 ? "Even" : "Odd"));
            if (a > 0) {
                System.out.println(a + " is Positive");
            } else if (a < 0) {
                System.out.println(a + " is Negative");
            } else {
                System.out.println(a + " is Zero");
            }
        }
    }
}
