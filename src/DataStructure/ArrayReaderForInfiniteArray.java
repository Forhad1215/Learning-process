package DataStructure;

public class ArrayReaderForInfiniteArray {
    private int[] arr;
    ArrayReaderForInfiniteArray(int[] arr) {
        this.arr = arr;
    }

    // Simulates "infinite" array access
    public int get(int index) {
        if (index >= arr.length) {
            return Integer.MAX_VALUE; // means out of bounds
        }
        return arr[index];
    }
}


