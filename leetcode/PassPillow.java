package leetcode;

public class PassPillow {
    public static void main(String[] args){
        int n = 18;
        int time = 38;

        int direction = 1;
        int i = 1;
        
        while (time > 0){
            
            if(i == n){
                direction = -1;
            }

            if(i == 1){
                direction = 1;
            }
            i = i + direction;
            time--;
        }

        System.out.println(i);
    }
}
