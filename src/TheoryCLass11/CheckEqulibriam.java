package TheoryCLass11;
import java.util.Scanner;
public class CheckEqulibriam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many numbers you want to put: ");
        int n= sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter your array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int start = 0;
        int end = arr.length-1;
        int mid = (start+end)/2;
        int sum1stHalf=0, sumLastHalf=0;
        for (int i = 0; i < mid; i++) {
            sum1stHalf+=arr[i];
        }
        for (int i = mid+1; i <arr.length; i++) {
            sumLastHalf+=arr[i];
        }
        int totalSum= sum1stHalf+ sumLastHalf + arr[mid];
        if(totalSum==0){
            System.out.println("The numbers are in equilibriam");
        }
        else{
            System.out.println("The numbers are not in equilibriam");
        }
    }

}
