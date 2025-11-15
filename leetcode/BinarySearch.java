package leetcode;

public class BinarySearch {

    public static int binarySearch(int[] arr, int key){
        int low = 0;
        int high = arr.length - 1;
        int index = -1;

        while(low <= high){
            int mid = low + (high - low)/2;

            if(arr[mid] == key){
                return mid;
            }

            if(arr[mid] < key){
                low = mid+1;
            }else{
                high = mid - 1;
            }
        }

        return index;
    }

    public static void main(String[] args){
        int a[] = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int key = 9;

        int index = binarySearch(a, key);

        System.out.println(index);
    }
}
