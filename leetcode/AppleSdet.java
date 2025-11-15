package leetcode;

public class AppleSdet {

    public static String printOccurences(String s){
        int len = s.length();
        String finalString = "";
        char ch = s.charAt(0);
        int c = 0;

        for(int i = 0; i < len; i++){

            if(ch == s.charAt(i)){
                c++;
            }

            else{
                finalString = finalString + ch + c;
                c = 1;
                ch = s.charAt(i);
            }

        }

        finalString = finalString + ch + c;
        
        return finalString;
    }
    public static void main(String[] args){
        String s1 = "aaAAbbCCddd";

        String result = printOccurences(s1);
        System.out.println(result);
    }
}
