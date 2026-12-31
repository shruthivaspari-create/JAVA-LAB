class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        setBalance(balance);
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance!");
        }
    }

    public void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class Experiment3 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("MALLESH", 5000);

        account.display();

        account.setBalance(7000);
        System.out.println("Updated Balance: " + account.getBalance());

        account.setBalance(-100);
        System.out.println("Final Balance: " + account.getBalance());
    }
}
 
