public class ExceptionHandlingDemo {
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String message) {
            super(message);
        }
    }

    static double withdraw(double balance, double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance. Available: " + balance);
        }
        return balance - amount;
    }

    public static void main(String[] args) {
        double balance = 500.0;
        try {
            balance = withdraw(balance, 150.0);
            System.out.println("Remaining balance: " + balance);
            balance = withdraw(balance, 600.0);
        } catch (InsufficientBalanceException | IllegalArgumentException e) {
            System.out.println("Handled exception: " + e.getMessage());
        } finally {
            System.out.println("Transaction attempt complete.");
        }
    }
}
