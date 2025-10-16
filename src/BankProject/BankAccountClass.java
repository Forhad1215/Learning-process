package BankProject;

import java.util.ArrayList;

public class BankAccountClass {
    private String name;
    private int id;
    private String password;
    private double balance;
    private  ArrayList<String> transactionHistory;

    // this constructor take account info for account users. 
    public BankAccountClass(String name, int id, String password, double initialBalance){
        this.name = name;
        this.id = id;
        this.password = password;
        this.balance= initialBalance;
        this.transactionHistory= new ArrayList<>();
        transactionHistory.add("Account created with balance: "+balance+ " BDT");

    }
// to get name and id and pass to login
    public String getname(){
        return name;
    }
    public int getid(){
        return id;
    }

    private boolean checkPassword(String pass){
        return this.password.equals(pass);
    }

    // code for deposit.
    public void deposit(double amount){
        if (amount<=0) {
        System.out.println("Deposit amount must be positive!");
        return;    
        } 

        balance+=amount;
        System.out.println("Succesfully deposited"+ amount + " BDT");
        System.out.println("Current balance " +balance + " BDT");
        transactionHistory.add("Deposited: "+amount+ " BDT. Balance: "+ balance+ " BDT");

    }

    // code for withdraw.
    public void withdraw(double amount, String pass){
        
        if(!checkPassword(pass)){
            System.out.println("Incorrect password. Transaction failed!");
            return;
        }
        if (amount>20000) {
            System.out.println("Withdrawal limis is 20,000 BDT per transaction.");
            return;
            
        }
        if (balance- amount< 500) {
            System.out.println("Can't withdraw. Minimum balance 500 tk required");
            return;
        }
        balance -= amount;
        System.out.println("Successfully withdrawn "+ amount+ "BDT");
        System.out.println("Current balance: "+ amount+ " BDT. Balance: "+balance+" BDT");
        transactionHistory.add("Withdrawn: "+ amount+ " BDT. Balance"+balance+ " BDT");
    }
    
    //code for check balance
    public void checkBalance(String pass){
        if(!checkPassword(pass)){
            System.out.println("Incorrect password. Cannot show balance!");
            return;
        }
        System.out.println("Current balance: "+ balance+ " BDT");
    }
    // for transaction history.
    public void showTransactions(String pass){
        if(!checkPassword(pass)){
            System.out.println("Incorrect password. Cannot show transaction!");
            return;

        }
        System.out.println("Transaction History for "+ name + " :");
        for(String t: transactionHistory){
            System.out.println(t);
        }
        
    } 
    
}

