 class Bank {
    // Private variables (Encapsulation)
    private String accountHolderName;
    private int accountNumber;
    private double balance;

    // Constructor
    public Bank(String name, int accNo, double initialBalance) {
        accountHolderName = name;
        accountNumber = accNo;
        balance = initialBalance;
    }

    // Getter methods
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

// Main class
public class BankAccount {
    public static void main(String[] args) {
        // Create BankAccount object
        Bank account = new Bank("John Doe", 12345, 1000.0);

        account.displayAccountDetails();

        account.deposit(500);
        account.withdraw(300);

        System.out.println("Current Balance: " + account.getBalance());
    }
}