package leetcode;

public class NegativeNumbers {

    public static int[] reArrangeNegativeNumbers(int[] a){
        int j = 0;
        int temp;

        for(int i = 0; i < a.length; i++){
            if(a[i] < 0){
                if(i != j){
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
                j++;
            }
        }

        return a;
    }
    public static void main(String[] args){
        int[] a = {1, -1, 3, -2, -3, 5, 6, -7};

        int[] result = reArrangeNegativeNumbers(a);

        for(int i = 0; i < result.length; i++){
            System.out.print(result[i] + " ");
        }
    }
}
