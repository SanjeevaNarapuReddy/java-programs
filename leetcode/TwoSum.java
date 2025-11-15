package leetcode;

public class TwoSum {

    public static int[] twoSum(int[] a, int target){
        int[] answer = new int[2];
        int len = a.length;

        for(int i = 0; i < len; i++){
            answer[0] = i;

            for(int j = i+1; j < len; j++){
                if(a[i] + a[j] == target){
                    answer[1] = j;
                    return answer;
                }
            }
        }

        return answer;
    }

    public static void main(String[] args){
        int[] nums = {2,7,11,15};
        int target = 9;

        int[] result = twoSum(nums, target);

        System.out.println("[" + result[0] + "," + result[1] + "]");
    }
}
