import java.util.Scanner;

public class Account {
    private double balance;

    // Constructor 1 – No argument
    public Account() {
        balance = 0;
    }

    // Constructor 2 – With initial balance
    public Account(double initialBalance) {
        balance = initialBalance;
    }

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Method to withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: Rs. " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Method to show balance
    public void showBalance() {
        System.out.println("Current Balance: Rs. " + balance);
    }

    // Main method to test
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Choose constructor
        System.out.print("Enter initial balance (or 0 for default): ");
        double inputBalance = sc.nextDouble();

        Account acc;
        if (inputBalance > 0) {
            acc = new Account(inputBalance);  // use parameterized constructor
        } else {
            acc = new Account();  // use default constructor
        }

        acc.showBalance();

        // Deposit
        System.out.print("Enter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        acc.deposit(depositAmount);

        // Withdraw
        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        acc.withdraw(withdrawAmount);

        // Final balance
        acc.showBalance();

        sc.close();
    }
}
