package DataStructure;

public class FindIndexinInfiniteSortedArray {
    public static int findRange(int [] arr, int target){
        int start=0;
        int end =1;
        while(target>arr[end]){
            int newStart = end+1;
            end = end+(end-start+1)*2;
            start = newStart;
    }
    return binarySearch(arr, target, start, end);
}
     public static int binarySearch(int[] arr, int target, int start, int end){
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
        int [] arr = {1,2,3,4,5,6,7,8,9,12,14,15,17,19,22,25,27,29,30};
        int target =25;
        int ans = findRange(arr, target);
        System.out.println(ans);
        }
        
}
