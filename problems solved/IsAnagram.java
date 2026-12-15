
import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {

        s = s.toLowerCase().replace(" ", "");
        t = t.toLowerCase().replace(" ", "");

        if (s.length() != t.length()) {
            return false;
        }

        int result[] = new int[26];
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int index = ch - 'a';
            result[index] += 1;
        }

        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            int index = ch - 'a';
            result[index] -= 1;
        }

        for (int i = 0; i < result.length; i++) {
            if (result[i] != 0) {
                return false;
            }
        }

        return true;
    }
}

class IsAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String t = sc.nextLine();

        Solution sol = new Solution();
        boolean res = sol.isAnagram(s, t);
        
        System.out.println(res);

        sc.close();
    }
}