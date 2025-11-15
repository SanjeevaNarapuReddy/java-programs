package geeksforgeeks;
import java.util.HashMap;

class Majority{
    public static void main(String args[]){
        // int[] a = {6,1,15,19,9,13,12,6,7,2,10,4,1,14,11,14,14,13};
        int[] a = {15};
        int len = a.length;

        Solution ans = new Solution();

        int ele = ans.majorityElement(a, len);

        System.out.println(ele);
    }
}

class Solution{
    public int majorityElement(int[] arr, int size){
        
        int max = 0;
        int result = -1;
        HashMap<Integer,Integer> myMap = new HashMap<Integer,Integer>();

        for(int i = 0; i < size; i++){
            myMap.put(arr[i],myMap.getOrDefault(arr[i],0) + 1);
            if(myMap.get(arr[i]) > max){
                max = myMap.get(arr[i]);
                result = arr[i];
            }
        }

        System.out.println(myMap);

        return (max > 0 && max > (size/2)) ? result : -1;
    }
}