package DataStructure;

public class SmallestLetterGreaterThanTarget {
    public static char ceilingNottarget(char [] arr, int target){
        int start =0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(target>=arr[mid]){
                start = mid+1;
            }
            else  {
                end = mid-1;
            }
        }
        return arr[start%arr.length];
    }
    public static void main(String[] args) {
        char[] arr = {'c','d','f', 'j','j','k','m'};
        char target = 'c';
        char ans = ceilingNottarget(arr, target);
        System.out.println("The smallest letter greater than target: "+ ans);
    }

}
