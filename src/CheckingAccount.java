public class CheckingAccount extends BankAccount{
    public double overdraftLimit=1000;

    public  CheckingAccount(String accountNumber, String holder, double balance){
        super(accountNumber,holder,balance);
    }

    public void withdraw(double amount){
        if(amount<=balance +overdraftLimit){
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount, "Withdrawal from current"));
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Overdraft limit exceeded.");
        }

    }

}
