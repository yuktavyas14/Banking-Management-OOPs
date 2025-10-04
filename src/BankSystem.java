import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankSystem {
    private List<BankAccount> accounts= new ArrayList<>();
    public void createAccount(Scanner sc){
        System.out.println("Enter account type (1 - Savings, 2 - Current): ");
        int type= sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Account Number: ");
        String name= sc.nextLine();
        System.out.println("Enter Initial deposit amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        String accNumber= "AC" + (accounts.size()+1);

        BankAccount account;
        if(type==1){
            account = new SavingsAccount(accNumber, name, amount);
        }
        else{
            account = new CheckingAccount(accNumber, name, amount);
        }
        accounts.add(account);
        System.out.println("Account created successfully! Account Number: " + accNumber);
    }

    public BankAccount findAccount(String accNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accNumber)) return acc;
        }
        return null;
    }
    public void listAccounts(){
        for(BankAccount acc: accounts){
            System.out.println(acc.getAccountInfo());
        }
    }
}
