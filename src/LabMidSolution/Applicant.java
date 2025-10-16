package LabMidSolution;

public class Applicant {
    private String name;
    private double annualIncome;
    private String nid;
    private String accNum;
    private int creditScore;

    public Applicant(String name, double annualIncome, String nid, String accNum, int creditScore){
        this.name= name;
        this.annualIncome= annualIncome;
        this.nid = nid;
        this.accNum= accNum;
        this.creditScore= creditScore;
    }
    public String getName(){
        return name;
    }
    public double getAnnualIncome(){
        return annualIncome;
    }
    public int getCreditScore(){
        return creditScore;
    }
    
    public boolean isElligible(){
        return creditScore>=600;
    }
    public double allowedMaxLoan(){
        if(creditScore>700){
            return 0.5*annualIncome;
        }
        else if(creditScore>600){
            return 0.3*annualIncome;
        }
        else{
            return 0.0;
        }
    }
}
