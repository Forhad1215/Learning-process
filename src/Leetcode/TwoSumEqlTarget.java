package Leetcode;
import java.util.*;

public class TwoSumEqlTarget {
    //bruteforce soln O(n 2(squre))
    // public static int[] find(int []arr, int target){
    //     int [] ans={-1,-1};
    //     for (int i = 0; i < arr.length; i++) {
    //         for (int j = i+1; j < arr.length; j++) {
    //                 if (arr[i]+arr[j]==target) {
    //                     ans[0]=i+1;
    //                     ans[1]=j+1;
    //                     return ans;
    //                 }
    //         }
    //     }
    //     return ans;
    // }
    // a better soln binary search + loop. O (nlog(n))
// /    public static int[] find(int []arr, int target){
//         int [] ans={-1,-1};
//         for (int i = arr.length-1; i >= 0; i--) {
//             int a = target-arr[i];
//             int b = binarySearch(arr, a);
//             if (b!=-1) {
//                 ans[0]=b;
//                 ans[1]=i+1;
//                 return ans;
//             }
//         }
//         return ans;
//     }
//better option: two pointer approach O (n)
    public static int [] checkSum(int [] arr, int target){
        int start = 0, end= arr.length-1;
        while(start<=end){
            int sum = arr[start]+arr[end];
            if(sum==target){
                return new int[]{start+1, end+1};
            }
            if(sum>target){
                end--;
            }
            else{
                start++;
            }
        }
        return new int[]{-1,-1};
    }
    // public static int binarySearch(int [] arr, int target){
    //     int start = 0 , end = arr.length-1;
    //     while(start<=end){
    //         int mid = start +(end-start)/2;
    //         if (arr[mid]==target) {
    //             return mid+1;
    //         }
    //         if(arr[mid]>target){
    //             end = mid-1;
    //         }
    //         else{
    //             start = mid+1;
    //         }
    //     }
    //     return -1;
    // }
    public static void main(String[] args) {
        int [] arr= {2,3,5,8,10,12};
        int target = 30;
        int []ans = checkSum(arr, target);
        System.out.println(Arrays.toString(ans));
       
    }

}


// import java.util.*;
// public class Leetcode {
//     public static boolean isPerfectSquare(int num) {
//         for (int i = 1; i*i <= num; i++) {
//             int sqr = i*i;
//             if(sqr==num){
//                 return true;
//             }
//         }
//         return false;
//     }
//     public static boolean isPerfactSqr(int n){
//         int start =1, end = n;
//         while(start<=end){
//             long mid = (long)start + (end-start)/2;
//             if(mid*mid==n){
//                 return true;
//             }
//             if(mid*mid>n){
//                 end = (int)mid-1;
//             }
//             else{
//                 start = (int)mid+1;
//             }
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         int num = 10;
//         System.out.println(isPerfectSquare(num));
//     }
// }
