package prob2;

public class CustomerAccountTest {
    public static void main(String[] args) {
        CustomerAccount account = new CustomerAccount("John Doe", "ACC123", 500);

        System.out.println("Initial Balance: " + account.getBalance());

        // Test Deposit
        try {
            account.deposit(200);
            System.out.println("Deposit successful. Balance: " + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Deposit failed: " + e.getMessage());
        }

        // Test Deposit with invalid amount
        try {
            account.deposit(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Deposit failed: " + e.getMessage());
        }

        // Test Withdraw valid
        try {
            account.withdraw(100);
            System.out.println("Withdraw successful. Balance: " + account.getBalance());
        } catch (AccountException e) {
            System.out.println("Withdraw failed: " + e.getMessage());
        }

        // Test Withdraw with invalid amount (zero)
        try {
            account.withdraw(0);
        } catch (AccountException e) {
            System.out.println("Withdraw failed: " + e.getMessage());
        }

        // Test Withdraw with insufficient balance
        try {
            account.withdraw(1000);
        } catch (AccountException e) {
            System.out.println("Withdraw failed: " + e.getMessage());
        }

        System.out.println("Final Balance: " + account.getBalance());
    }
}
