package geeksforgeeks;
import java.util.Arrays;

public class KthSmallest {
    public static void main(String[] args){
        int[] arr = {7,10,4,3,20,15};
        int len = arr.length;
        int k = 3;

        Solution_Kth myObj = new Solution_Kth();
        System.out.println(myObj.kthsmallest(arr,0,len-1,k));
    }
}

class Solution_Kth{
    public int kthsmallest(int[] a, int l, int r, int k){
        
        Arrays.sort(a);
        return a[k-1];
    }
}