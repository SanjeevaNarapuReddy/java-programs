package leetcode;

public class RestoreMatrix {

    public static int[][] restoreMatrix(int[] row, int[] col){

        int[][] finalMatrix = new int[row.length][col.length];
        int x = 0;
        int y = 0;

        while(x < row.length && y < col.length){
            finalMatrix[x][y] = Math.min(row[x], col[y]);

            row[x] = row[x] - finalMatrix[x][y];
            col[y] = col[y] - finalMatrix[x][y];

            if(row[x] == 0){
                x++;
            }else{
                y++;
            }
        }

        return finalMatrix;
    }

    public static void main(String[] args){
        int[] rowSum = {3,8};
        int[] colSum = {4,7};

        int[][] result = restoreMatrix(rowSum, colSum);

        result.clone();
    }
}
