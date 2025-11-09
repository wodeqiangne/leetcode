import java.util.HashMap;
import java.util.Map;

public class Permutation567 {
    public boolean checkInclusion(String s1, String s2) {
        int[] count = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i) - 'a']++;
        }
        int s1len = s1.length();
        int s2len = s2.length();
        int[] target = new int[26];
        for (int i = 0; i < s2len; i++) {
            target[s2.charAt(i) - 'a']++;
            if (i + 1 >= s1len) {
                if (i + 1 - s1len > 0) {
                    target[s2.charAt(i - s1len) - 'a']--;
                }
                int j = 0;
                for ( ; j < 26; j++) {
                    if (count[j] != target[j]) {
                        break;
                    }
                }
                if (j == 26) {
                    return true;
                }
            }
        }
        return false;
    }


    public boolean reportSpam(String[] message, String[] bannedWords) {
        Map<String, Integer> map = new HashMap<>();
        for (String bannedWord : bannedWords) {
            map.put(bannedWord, map.getOrDefault(bannedWord, 0) + 1);
        }
        int cc = 0;
        for (String word : message) {
            if (map.containsKey(word)) {
                cc++;
            }
        }
        return cc > 1;

    }
}
