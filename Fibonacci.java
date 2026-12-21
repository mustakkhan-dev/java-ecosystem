import java.util.Scanner;

public class Fibonacci {
    static void printIterative(int terms) {
        long a = 0, b = 1;
        System.out.print("Iterative: ");
        for (int i = 0; i < terms; i++) {
            System.out.print(a + (i + 1 < terms ? " " : ""));
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    static long fibRecursive(int n) {
        if (n <= 1) return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter number of terms: ");
            int terms = sc.nextInt();
            if (terms <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }
            printIterative(terms);
            int recTerms = Math.min(terms, 35);
            System.out.print("Recursive (first " + recTerms + "): ");
            for (int i = 0; i < recTerms; i++) {
                System.out.print(fibRecursive(i) + (i + 1 < recTerms ? " " : ""));
            }
            System.out.println();
        }
    }
}
