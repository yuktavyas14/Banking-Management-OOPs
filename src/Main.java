import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Scanner sc= new Scanner(System.in);
//        BankAccount acc1= new SavingsAccount("alice", "shdkl",500);
//        BankAccount acc2= new CheckingAccount("bob","kashk",1000);
//        System.out.println(acc1.getAccountInfo());
//        acc1.deposit(2000);
//        acc2.deposit(2000);
//        System.out.println("Balance: " + acc1.getBalance());
//
//        System.out.println("\n" + acc2.getAccountInfo());
//        acc2.withdraw(500); // test overdraft
//        System.out.println("Balance: " + acc2.getBalance());

        Scanner sc = new Scanner(System.in);
        BankSystem bank = new BankSystem();
        while(true){
            System.out.println("\n=== Bank Menu ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. List All Accounts");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice= sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    bank.createAccount(sc);
                    break;
                    case 2:
                        System.out.println("Enter Account Number: ");
                        String accNump= sc.nextLine();
                        BankAccount acc= bank.findAccount(accNump);
                        if(acc != null){
                            System.out.println("Entrer deposit amount");
                            double amt= sc.nextDouble();
                            acc.deposit(amt);
                        }
                        else{
                            System.out.println("Account not found");
                        }
                        break;

                        case 3:
                            System.out.println("Enter Account Number: ");
                            String accNumBal = sc.nextLine();
                            BankAccount accBal = bank.findAccount(accNumBal);
                            if (accBal != null) {
                                System.out.print("Enter amount to withdraw: ");
                                double amt = sc.nextDouble();
                                accBal.withdraw(amt);
                            } else {
                                System.out.println("Account not found.");
                            }
                            break;
                            case 4:
                                System.out.println("Enter Account Number: ");
                                String accNumberBal = sc.nextLine();
                                BankAccount accBals= bank.findAccount(accNumberBal);
                                if (accBals != null) {
                                    System.out.println("Current Balance: $" + accBals.getBalance());
                                } else {
                                    System.out.println("Account not found.");
                                }
                                break;
                                case 5:
                                    System.out.println("Enter Account Number: ");
                                    String accNumbers = sc.nextLine();
                                    BankAccount accHist = bank.findAccount(accNumbers);
                                    if (accHist != null) {
                                        accHist.printTransactions();
                                    } else {
                                        System.out.println("Account not found.");
                                    }
                                    break;
                                    case 6:
                                        bank.listAccounts();
                                        break;
                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");

            }
        }

    }


}