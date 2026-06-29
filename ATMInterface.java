import java.util.Scanner;

// Bank Account Class
class BankAccount {
    private double balance;

    // Constructor
    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    // Deposit Method
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Rs. " + amount + " deposited successfully.");
    }

    // Withdraw Method
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Rs. " + amount + " withdrawn successfully.");
            return true;
        } else {
            System.out.println("Insufficient Balance!");
            return false;
        }
    }

    // Get Balance Method
    public double getBalance() {
        return balance;
    }
}

// ATM Class
class ATM {
    private BankAccount account;
    private Scanner sc;

    // Constructor
    public ATM(BankAccount account) {
        this.account = account;
        sc = new Scanner(System.in);
    }

    // ATM Menu
    public void start() {
        int choice;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit (Rs.): ");
                    double depositAmount = sc.nextDouble();

                    if (depositAmount > 0) {
                        account.deposit(depositAmount);
                    } else {
                        System.out.println("Invalid amount! Please enter a positive value.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw (Rs.): ");
                    double withdrawAmount = sc.nextDouble();

                    if (withdrawAmount > 0) {
                        account.withdraw(withdrawAmount);
                    } else {
                        System.out.println("Invalid amount! Please enter a positive value.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }

    // Check Balance
    private void checkBalance() {
        System.out.printf("Current Balance: Rs. %.2f%n", account.getBalance());
    }
}

// Main Class
public class ATMInterface {

    public static void main(String[] args) {

        // Create Bank Account with Initial Balance
        BankAccount account = new BankAccount(10000);

        // Create ATM
        ATM atm = new ATM(account);

        // Start ATM
        atm.start();
    }
}