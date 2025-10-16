
package Leetcode;

public class SqureRoot {
    public int sqrt(int x){
        return binarysearch( x);
    }
    public static int binarysearch(int target) {
        int start = 0;
        int end = target;
        while(start<=end){
            int mid = start + (end - start)/2;
            long square=(long)mid*mid;
            if (target==square) {
                return mid;
                
            }
            else if(target>square){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return end;
    }
}
