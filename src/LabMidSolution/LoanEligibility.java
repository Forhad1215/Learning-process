package LabMidSolution;

import java.util.Scanner;

public class LoanEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Applicant name: ");
        String name = sc.nextLine();
        System.out.println("Annual income");
        double annualIncome = sc.nextDouble();
        System.out.println("NID number: ");
        String nid = sc.nextLine();
        sc.nextLine();
        System.out.println("Account number: ");
        String accNum = sc.nextLine();
        System.out.println("Cresit score: ");
        int creditScore= sc.nextInt();
        sc.nextLine();

     
        Applicant a1 = new Applicant(name, annualIncome, nid, accNum, creditScore);
        if (!a1.isElligible()) {
            System.out.println("Not eligible.");
            
        }
        else {
            double maxLoan = a1.allowedMaxLoan();
            System.out.println("You can get loan upto: "+maxLoan);
        }
   
    }

}
