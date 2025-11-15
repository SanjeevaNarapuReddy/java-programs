package geeksforgeeks;
public class Kadanas {
    public static int solution(int[] a){
        int max_so_far = Integer.MIN_VALUE;
        int max_end_here = 0;

        for(int i = 0; i < a.length; i++){
            max_end_here = max_end_here + a[i];

            if(max_end_here > max_so_far){
                max_so_far = max_end_here;
            }

            if(max_end_here < 0){
                max_end_here = 0;
            }
        }

        return max_so_far;
    }
    public static void main(String[] args){

        int[] arr = {-2,-3,4,-1,-2,1,5,-3};

        solution(arr);
    }
}
