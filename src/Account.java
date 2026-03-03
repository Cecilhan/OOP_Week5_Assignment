public class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
        balance = 0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Not enough balance");
        }
    }

    public void transfer(Account other, double amount) {
        if (amount <= balance) {
            balance -= amount;
            other.deposit(amount);
        } else {
            System.out.println("Not enough balance");
        }
    }
}