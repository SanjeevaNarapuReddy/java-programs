package leetcode;

import java.util.ArrayList;

public class CircularGame {
    public static int findTheWinner(int f, int k){
        
        
        ArrayList<Integer> rotateList = new ArrayList<Integer>();

        for(int i = 1; i <= f; i++){
            rotateList.add(i);
        }

        
        while(rotateList.size() > 1){
            
        }

        //System.out.println(rotateList);

        return rotateList.get(0);
    }
    public static void main(String[] args){
        int friends = 6;
        int k = 5;

        int winner = findTheWinner(friends,k);

        System.out.println(winner);
    }
}
