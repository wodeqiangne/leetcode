package leetcode;

import java.util.*;

public class Let76 {

    public String minWindow(String s, String t) {

        HashMap<Character, Integer> m = new HashMap<>();
        HashMap<Character, Integer> n = new HashMap<>();

        for (char c : t.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0) + 1);
        }

        int start = 0; int end = -1;
        String ans = "";


        while (end < s.length()) {
            end++;
            if (end < s.length() && m.containsKey(s.charAt(end))) {
                n.put(s.charAt(end), n.getOrDefault(s.charAt(end), 0) + 1);
            }

            while(check(m, n) && start <= end) {
                if (ans.isEmpty() || ans.length() > end - start) {
                    ans = s.substring(start, end + 1);
                }

                if (start < s.length() && m.containsKey(s.charAt(start))) {
                    n.put(s.charAt(start), n.getOrDefault(s.charAt(start), 0) - 1);
                }

                start++;
            }

        }
        return ans;
    }

    public static boolean check(HashMap<Character, Integer> m, HashMap<Character, Integer> n) {
       for (Map.Entry<Character, Integer> entry : m.entrySet()) {
           if (!n.containsKey(entry.getKey()) || n.get(entry.getKey()) < entry.getValue()) {
               return false;
           }
       }
        return true;
    }
}
