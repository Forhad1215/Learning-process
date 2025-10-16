package DataStructure;

public class FindFloor {
    public static int findFloor(int [] arr, int target) {
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end - start)/2;
            if (target==arr[mid]) {
                return mid;
                
            }
            else if(target>arr[mid]){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return end;
    }
    public static void main(String[] args) {
        int [] arr = {2,3,4,5,6,7,8,9,12,12,12,12,12,14,15,16,17,178,432,5634};
        int target = 13;
        int ans = findFloor(arr, target);
        System.out.println("The index of the greatest element that is equal or smaller than target is:  "+ ans);

    }
}
