package LabClass4;

import java.util.Scanner;

public class SwapInADigit {
    public static void main(String[] args) {
        
       int [] arr = {3,5,6,7,8,9,1,5};

        for (int j = 0; j < arr.length; j++) {
            int temp = arr[j];
            arr[j]= arr[++j];
            arr[j] = temp;
        }    

        System.out.println("The reverse number is : ");
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j]);
        }
    }
}
