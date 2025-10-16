package Exercise;

import java.util.Scanner;

public class FindFirstAndLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Write the digit to get first and last digit: ");
        int n = sc.nextInt();
        int lastDigit = n%10;
        int newN= n;
        while(n<0){
            newN=newN%10;
            newN/=10; 
        }
        int firstDigit = newN;
        System.out.println("The first and last digit of "+n+" is: "+firstDigit+" "+ lastDigit);
    }

}
