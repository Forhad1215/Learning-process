package DataStructure;

public class SimpleBinarySearch {
    public static int binarySearch(int[] arr, int target){
    int start = 0;
    int end = arr.length- 1;
    while(start<=end){
        int mid = start + (end-start)/2;
        if(target==arr[mid]){
            return mid;
        }
        else if(target> arr[mid]){
            start = mid+1;
        }
        else{
            end = mid-1;
        }
    }
    return -1;
}
    public static void main(String[] args) {
        int [] arr = {2,4,5,6,7,8,9,14,15,23,33,56,76,77};
        int target = 15;
        int ans = binarySearch(arr, target);
       System.out.println("The index of the target is "+ans);
        
    }
}
