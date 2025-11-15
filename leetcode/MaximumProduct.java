package leetcode;

public class MaximumProduct {

    public static long findMaximumProduct(int[] a){
        long max_product = 1;
        long max_end = Long.MIN_VALUE;

        for(int i = 0; i < a.length; i++){
            
            max_product = max_product * a[i];

            if(max_product > max_end){
                max_end = max_product;
            }
        }

        return max_end;
    }

    public static void main(String[] args) {
        int[] arr = {-1,0,-2,4,3};
        //int[] arr = {-1,0};

        long answer = findMaximumProduct(arr);
        System.out.println(answer);
    }
}
