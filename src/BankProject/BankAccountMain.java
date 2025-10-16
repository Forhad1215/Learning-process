package BankProject;
import java.util.Scanner;

public class BankAccountMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Enter your ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Set your password: ");
        String password = sc.nextLine();
        System.out.println("Enter initial deposit: ");
        double initialBalance = sc.nextDouble();
        sc.nextLine();

        BankAccountClass account1= new BankAccountClass(name, id, password, initialBalance);

        boolean exit = false;
        while(!exit){
            System.out.println("--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3.Check Balance");
            System.out.println("4 Show Transaction History");
            System.out.println("5. Exit");
            System.out.println("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    account1.deposit(dep);
                    break;
                case 2:
                    System.out.println("Enter amount to withdraw: ");
                    double w = sc.nextDouble();
                    System.out.println("Enter your password: ");
                    String pass = sc.nextLine();
                    account1.withdraw(w, pass);
                    break;
                case 3:
                    System.out.println("Enter your password: ");
                    String p = sc.nextLine();
                    account1.checkBalance(p);
                    break;
                case 4:
                    System.out.println("Enter your password: ");
                    String tp= sc.nextLine();
                    account1.showTransactions(tp);
                    break;
                case 5:
                    exit = true;
                    System.out.println("Have a great day. ");
                    break;
                default: 
                    System.out.println("Invalid option! Try again. ");

            }       
        
        }
    }
}


