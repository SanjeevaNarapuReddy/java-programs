package leetcode;

import java.util.ArrayList;
import java.util.List;

public class MatrixLuckyNumbers {

    public static List<Integer> luckyNumbers(int[][] matrix){
        List<Integer> myList = new ArrayList<Integer>();
        int len = matrix.length;
        int column = 0;

        for(int i = 0; i < len; i++){
            int rowMin = matrix[i][0];

            for(int j = 0; j < matrix[i].length; j++){
                if(rowMin > matrix[i][j]){
                    rowMin = matrix[i][j];
                    column = j;
                }
            }

            int colMax = matrix[i][column];
            for(int k = 0; k < len; k++){
                if(colMax < matrix[k][column]){
                    colMax = matrix[k][column];
                }
            }

            if(rowMin == colMax){
                myList.add(rowMin);
            }
        }


        return myList;
    }

    public static void main(String[] args){
        //int a[][] = {{3,7,8},{9,11,13},{15,16,17}};
        int a[][] = {{1,10,4,2},{9,3,8,7},{15,16,17,12}};

        List<Integer> resultList = luckyNumbers(a);

        System.out.println(resultList);
    }
}
