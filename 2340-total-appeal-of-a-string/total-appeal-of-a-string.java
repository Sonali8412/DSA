class Solution {
    public long appealSum(String s) {
        long totalAppeal = 0;
        long currentAppeal = 0;
        int[] lastSeen = new int[26];
        
        // Initialize lastSeen with -1 (no character seen yet)
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            
            // Add the contribution of the current character ending at index i
            // It adds +1 appeal to all substrings starting after its last occurrence
            currentAppeal += (i - lastSeen[c]);
            
            // Add the total appeal of all substrings ending at index i to the overall sum
            totalAppeal += currentAppeal;
            
            // Update the last seen index for this character
            lastSeen[c] = i;
        }

        return totalAppeal;
    }
}