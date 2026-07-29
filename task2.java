class BankAccount {

    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } 
        else if (amount > balance) {
            System.out.println("Insufficient Balance");
        } 
        else {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        }
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}

public class task2 {
    public static void main(String[] args) {

        BankAccount account =
                new BankAccount(12345, "Amit", 5000);

        account.deposit(2000);
        account.withdraw(3000);
        account.checkBalance();
    }
}