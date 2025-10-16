package LabMidSolution;

public class FactorialRecursive {
    public static int checkFactorial(int n){
        if(n<0)
          return -1;
        if (n==0) {
            return 1;
        }
        if (n==1) {
            return 1;
        }
        return n*checkFactorial(n-1);
    }
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Write the number to get factorial: ");
        // int n = sc.nextInt();
        int lastDigit = 5;
        System.out.println("Factorial of your number is: "+checkFactorial(lastDigit));
    }

}
