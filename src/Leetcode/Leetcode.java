package Leetcode;
import java.util.*;
public class Leetcode {
    public static int arrangeCoins(int n) {
        int count = 0;
     for (int i = 0; i < n; i++) {
        n-=i;
        if(n<0){
            break;
        }
        else count ++;
     }  
     return count; 
    }
    public static void main(String[] args) {
        System.out.println(arrangeCoins(5));
    }
}

