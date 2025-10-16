package DataStructure;
//https://leetcode.com/problems/build-array-from-permutation/description/
import java.util.Scanner;
public class PermutitionOfArray {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("How many numbers you want to put: ");
        int n= sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter your array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int [] ans= new int[n];
        // 4 5 6 7
        // 0 1 2 3 index
        for (int i = 0; i < ans.length; i++) {
            ans[i]= arr[arr[i]];
        }
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]+ " ");
        }
    }

}
