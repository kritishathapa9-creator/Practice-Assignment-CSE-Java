//Name: Kritisha Thapa Class: BIT P (116245)
//Question:10
class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Rs. " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Withdrawal denied.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn Rs. " + amount);
        }
    }
}

public class ATMSimulation {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(5000);

        System.out.println("Starting balance: Rs. " + account.getBalance());
        account.withdraw(2000);
        account.withdraw(-300);
        account.withdraw(20000);
        account.deposit(700);
        System.out.println("Final balance: Rs. " + account.getBalance());
    }
}
