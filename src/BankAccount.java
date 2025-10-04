import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    protected double balance;
    protected List<Transaction> transactions = new ArrayList<>();

    public  BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount, "Deposited to account"));
            System.out.println("Deposited: $" + amount);
        }
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public abstract void withdraw(double amount);
    public double getBalance(){
        return balance;
    }
    public String getAccountInfo(){
        return "Account No: " + accountNumber + ", Holder: " + accountHolderName + ", Balance: $" + balance;
    }
    public void printTransactions(){
        System.out.println("Transaction history for account: " + accountNumber);
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}
