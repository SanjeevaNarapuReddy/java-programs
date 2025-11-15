package geeksforgeeks.july26;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

// User function Template for Java
class Solution {
    boolean kPangram(String str, int k) {
        // code here
        ArrayList<Character> myList = new ArrayList<Character>();
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == ' '){
                continue;
            }
            myList.add(str.charAt(i));
        }
        
        int listLength = myList.size();
        if(listLength < 26) return false;
        
        Set<Character> mySet = new HashSet<Character>();
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == ' '){
                continue;
            }
            mySet.add(str.charAt(i));
        }
        
        
        int ops = 26 - mySet.size();
        return ops <= k;
    }
}
