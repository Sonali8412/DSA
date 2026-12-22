import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (char c : s.toCharArray()) {
            if (freq[c - 'a'] == 0) {
                distinct++;
            }
            freq[c - 'a']++;
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int toDelete = distinct - k;
        int deletions = 0;

        for (int count : freq) {
            if (count > 0) {
                deletions += count;
                toDelete--;
                if (toDelete == 0) {
                    break;
                }
            }
        }

        return deletions;
    }
}