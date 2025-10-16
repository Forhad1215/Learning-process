package DataStructure;

public class SmallestEqualorGreaterThanTarget {
        public static int binarySearchGreatest(int[] arr, int target){
            int start = 0;
            int end = arr.length- 1;
            while(start<=end){
                int mid = start + (end-start)/2;
                if(target==arr[mid]){
                    return mid;
                }
                else if(target> arr[mid]){
                    start = mid+1;
 //even if target not available still start have to mid+1 cuz if target is greater than mid then there is no way that mid could be possible ans.
                }
                else{
                    end = mid-1;
//even if target not available and target is less than mid than mid could also be a possible ans. so we have to consider mid also.but for loop running we have to write mid -1. but in the end of the loop mid will also be considered. 
                }
            }
            return start;
    //if target is there then it will return target index but if it is not here than by the end of the loop start will be greater than end and start will be the smallest number which is smaller than target. 
}

    public static void main(String[] args) {
        int [] arr = {2,3,4,5,8,9,15,16,17,24,26,27,28,35,37,37,44,44,44,44,46,76,78};
        int target = 25;
        int ans= binarySearchGreatest(arr, target);
        System.out.println("The index of the smallest element that is equal or greater than target is: "+ ans);
        
    }

}

