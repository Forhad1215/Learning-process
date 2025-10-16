package DataStructure;
//https://leetcode.com/problems/concatenation-of-array/description/

import java.util.Scanner;

public class ConcatenationOfArray {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("How many numbers you want to put: ");
        int n= sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter your array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int [] ans= new int[n*2];
        for (int i = 0; i < n; i++) {
            ans[i]= arr[i];
            ans[i+n]=  arr[i];
        }
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]+ " ");
        }

    }

}
