package Exercise;

import java.util.Scanner;

public class SumOfEvenNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Write the number: ");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 2; i <= n; i+=2){
            sum+=i;
        }
        System.out.println("Summetion of 2 to n even number is : "+ sum);
    }

}
