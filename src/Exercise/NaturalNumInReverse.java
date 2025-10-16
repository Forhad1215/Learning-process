package Exercise;

import java.util.Scanner;

public class NaturalNumInReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Write a number to get reverse Natural numbers: ");
        int n = sc.nextInt();
        System.out.println("Reverse natural numbers are: ");
        while(n>0){
            System.out.print(n+" ");
            n--;
        }

    }

}
