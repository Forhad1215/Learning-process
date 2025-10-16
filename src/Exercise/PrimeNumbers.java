package Exercise;

import java.util.Scanner;

public class PrimeNumbers {
    public static boolean isPrime(int n ){
        if(n<=1)
        return false;
        if(n==2)
        return true;
        if(n%2==0){
            return false;
        }
        for(int i = 3; i <=Math.sqrt(n); i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void printPrime(int a, int b){
        for(int i = a; i<=b; i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.println("The prime numbers between 1 to "+ n);
        printPrime(1, n);
    }
}
