class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];

        // dp[l] = minimum cost to divide suffix nums[l..n-1]
        for (int l = n - 1; l >= 0; l--) {
            long minVal = Long.MAX_VALUE;
            long suffixCost = totalCost - prefCost[l];
            long kPenalty = k * suffixCost;

            for (int r = l; r < n; r++) {
                long subCost = prefCost[r + 1] - prefCost[l];
                long current = prefNums[r + 1] * subCost + kPenalty + dp[r + 1];
                if (current < minVal) {
                    minVal = current;
                }
            }
            dp[l] = minVal;
        }

        return dp[0];
    }
}