package geeksforgeeks;
public class Toeplitz {
    
    public static boolean toeplitz(int[][] a){
        int rows = a.length;
       // int columns = a[0].length;
        boolean flag = true;
        int val = a[0][0];
        
        for(int i = 1; i < rows; i++){
            if(val != a[i][i]){
                flag = false;
            }
        }

        return flag;
    }

    public static void main(String[] args){
        int[][] a1 = {{6},
                       {4,6,7},
                       {3,4,6},{5}};

        /*int[][] a2 = {{1,2,3},
                      {4,5,6}}; */

        System.out.println(toeplitz(a1));

    }
}
