package leetcode;

public class WaterBottles {

    public static int numWaterBottles(int bottles, int exchange){
        int total = bottles;
        int drink;
        int rem = 0;

        while(bottles >= exchange){
            drink = bottles/exchange;
            rem = bottles%exchange;
            bottles = drink + rem;
            total = total + drink;
        }

        return total;
    }

    public static void main(String[] args){
        int numBottles = 9;
        int numExchange = 3;

        int sol = numWaterBottles(numBottles, numExchange);

        System.out.println(sol);
    }
}
