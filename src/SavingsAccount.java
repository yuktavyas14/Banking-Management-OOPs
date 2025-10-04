public class SavingsAccount extends BankAccount{
    private final double withdrawLimit=500;

    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }
    public void withdraw(double amount) {
        if(amount>0 && amount<=balance && amount<=withdrawLimit) {
            balance-=amount;
            transactions.add(new Transaction("Withdraw", amount, "Withdrawal from savings"));
            System.out.println("Withdrawn: $" + amount);

        } else {
            System.out.println("Withdrawal failed. Limit or balance exceeded.");
        }
    }
}
