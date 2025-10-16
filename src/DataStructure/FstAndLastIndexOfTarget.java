package DataStructure;

public class FstAndLastIndexOfTarget {
    public static int searchIndex(int[] arr, int target, boolean findStrtIndex){
        int ans = -1;
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(target>arr[mid]){
                start = mid+1;
            }
            else if (target<arr[mid]){
                end = mid-1;
            }
            else{
                ans=mid;
                if(findStrtIndex){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
        }
        return ans;

    }
    public static void main(String[] args) {
        int [] arr= { 2,3,4,5,7,7,7,7,7,8,8,8,9,10};
        int target = 7;
        int [] ans = {-1,-1};
        ans[0]= searchIndex(arr, target, true);
        ans[1]= searchIndex(arr, target, false);
        System.out.println("The index of first and last index of target is: ");
        for(int num: ans){
            System.out.print(num + " ");
        }
    }

}
