package DataStructure;
//https://leetcode.com/problems/running-sum-of-1d-array/description/
import java.util.Scanner;

public class RunningSumOfArray {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("What the size of your array:  ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int [] ans = new int[n];
        // 1 3 5
        // 1+3 4+3 5+7
        int sum =0;
        for (int i = 0; i < ans.length; i++) {
            sum+= arr[i];
            ans[i]= sum;
        }
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]+" ");
        }
    }
}
