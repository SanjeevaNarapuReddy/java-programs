package geeksforgeeks;
public class Equilibrium {
    public static void main(String args[]){
        int a[] = {1,3,5,2,2};

        EquilibriumPoint myObj = new EquilibriumPoint();

        int k = myObj.equilibriumPoint(a, a.length);
        System.out.println(k);
    }
}

class EquilibriumPoint{
    public int equilibriumPoint(int a[], int n){

        int sum = 0;

        for(int i = 0; i < n; i++){
            sum += a[i];
        }

        int l_sum = 0;
        int r_sum = sum;

        for(int i = 0; i < n; i++){
            l_sum = l_sum + a[i];

            if(l_sum == r_sum){
                return i+1;
            }
            r_sum = sum - l_sum;

            //System.out.println(l_sum);
            //System.out.println(r_sum);
        }

        return -1;
    }
}