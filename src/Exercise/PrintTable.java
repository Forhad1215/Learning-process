package Exercise;

import java.util.Scanner;

public class PrintTable {
    public static void printTable(int n){
        int i = 1;
        while(i<= 10){
            System.out.println(n+" * "+i+" = "+n*i);
            i++;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Write the number to get table: ");
        int n = sc.nextInt();
        printTable(n);
    }

}
