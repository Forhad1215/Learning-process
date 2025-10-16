package DataStructure;

public class PeakIndexInMountainArray {
    public static int peakIndex(int [] arr){
        int start = 0;
        int end = arr.length-1;
        while (start<=end){
            int mid = start+ (end-start)/2;
            if(arr[mid]<arr[mid+1]){
                start = mid +1;
            }
            else{
                end = end -1;
            }
        }
        return start;
    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,6,10,2004,3,2,1};
        System.out.println("Peak array of an array is : "+peakIndex(arr));
    }

}
