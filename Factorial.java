import java.util.Scanner;

public class Factorial {
    static long factorialIterative(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    static long factorialRecursive(int n) {
        if (n <= 1) return 1;
        return n * factorialRecursive(n - 1);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer (0-20): ");
            int n = sc.nextInt();
            if (n < 0 || n > 20) {
                System.out.println("Please enter an integer between 0 and 20.");
                return;
            }
            System.out.println("Iterative factorial(" + n + ") = " + factorialIterative(n));
            System.out.println("Recursive factorial(" + n + ") = " + factorialRecursive(n));
        }
    }
}
