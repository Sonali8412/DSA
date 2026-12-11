class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }

        // earliest[i]: earliest index in t where s[0..i-1] finishes matching (-1 if impossible)
        int[] earliest = new int[m + 1];
        earliest[0] = -1;
        int tIdx = 0;
        for (int i = 0; i < m; i++) {
            while (tIdx < n && t.charAt(tIdx) != s.charAt(i)) {
                tIdx++;
            }
            if (tIdx < n) {
                earliest[i + 1] = tIdx;
                tIdx++;
            } else {
                for (int k = i + 1; k <= m; k++) {
                    earliest[k] = -1;
                }
                break;
            }
        }

        // Already a subsequence with 0 replacements
        if (earliest[m] != -1) {
            return true;
        }

        // latest[i]: latest index in t where s[i..m-1] can start matching (n if impossible)
        int[] latest = new int[m + 1];
        latest[m] = n;
        int rIdx = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (rIdx >= 0 && t.charAt(rIdx) != s.charAt(i)) {
                rIdx--;
            }
            if (rIdx >= 0) {
                latest[i] = rIdx;
                rIdx--;
            } else {
                for (int k = i; k >= 0; k--) {
                    latest[k] = n;
                }
                break;
            }
        }

        // Try replacing s[i] with a character that matches some index k in t strictly between
        // earliest[i] (exclusive) and latest[i + 1] (exclusive).
        for (int i = 0; i < m; i++) {
            int left = earliest[i];       // -1 when i == 0 (no prefix needed)
            int right = latest[i + 1];    // n when i == m - 1 (no suffix needed)

            boolean prefixOk = (i == 0) || (left != -1);
            boolean suffixOk = (i == m - 1) || (right != n);

            // Number of indices k in t with left < k < right is (right - left - 1).
            if (prefixOk && suffixOk && (right - left - 1) >= 1) {
                return true;
            }
        }

        return false;
    }
}