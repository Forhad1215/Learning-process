package LabMidSolution;

public class Account {
    private String name;
    private int id;
    private String password;
    private double balance;
    
    public Account(String name, int id, String password, double initialBalance){
        this.name = name;
        this.id = id;
        this.password = password;
        this.balance= initialBalance;
    }
    public String getname(){
        return name;
    }
    public int getid(){
        return id;
    }

    private boolean checkPassword(String pass){
        return this.password.equals(pass);
    }

    public void deposit(double amount){
        if (amount<=0) {
        System.out.println("Deposit amount must be positive!");
        return;    
        } 

        balance+=amount;
        System.out.println("Succesfully deposited"+ amount + " BDT");
        System.out.println("Current balance " +balance + " BDT");
    }
    public void checkBalance(String pass){
        if(!checkPassword(pass)){
            System.out.println("Incorrect password. Cannot show balance!");
            return;
        }
        System.out.println("Current balance: "+ balance+ " BDT");
    }

    public void withdraw(double amount, String pass){
        if(!checkPassword(pass)){
            System.out.println("Incorrect password. Transaction failed!");
            return;
        }
        if (amount>balance) {
            System.out.println("You dont have sufficient balance..");
            return;
            
        }
        balance -= amount;
        System.out.println("Successfully withdrawn "+ amount+ "BDT");
        System.out.println("Current balance: "+ amount+ " BDT. Balance: "+balance+" BDT");
    }
    
}
