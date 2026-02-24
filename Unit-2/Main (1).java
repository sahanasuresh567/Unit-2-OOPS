import java.util.Scanner;
class Transaction {
    private String type;
    private double amount;
    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }
    public String getDetails() {
        return type + " : " + amount;
    }
}
abstract class Account {
    protected String accountHolder;
    protected double balance;
    public Account(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract void showBalance();
}
class BankAccount extends Account {
    private Transaction lastTransaction;
    public BankAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            lastTransaction = new Transaction("Deposit", amount);
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
 @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            lastTransaction = new Transaction("Withdraw", amount);
            System.out.println("Amount withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
    @Override
    public void showBalance() {
        System.out.println("Current Balance: " + balance);
    }
    public void showLastTransaction() {
        if (lastTransaction != null) {
            System.out.println("Last Transaction -> " + lastTransaction.getDetails());
        } else {
            System.out.println("No transactions yet.");
        }
    }
}
public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
  System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        Account account = new BankAccount(name, balance);
        int choice;
        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Show Last Transaction");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            if (choice == 5) {
                System.out.println("Thank you for using the Bank System.");
                break;
            }
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble()
 account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.showBalance();
                    break;
                case 4:
                    ((BankAccount) account).showLastTransaction();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}










