import java.util.Scanner;

public class FourthProgram {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter first number: ");
            double x = sc.nextDouble();
            System.out.print("Enter operator (+, -, *, /): ");
            char op = sc.next().charAt(0);
            System.out.print("Enter second number: ");
            double y = sc.nextDouble();

            switch (op) {
                case '+' -> System.out.println("Result: " + (x + y));
                case '-' -> System.out.println("Result: " + (x - y));
                case '*' -> System.out.println("Result: " + (x * y));
                case '/' -> {
                    if (y == 0) {
                        System.out.println("Error: Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + (x / y));
                    }
                }
                default -> System.out.println("Invalid operator: " + op);
            }
        }
    }
}
