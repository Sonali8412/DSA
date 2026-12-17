class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // leftLen[i]: length of longest arithmetic subarray ending at i
        // leftDiff[i]: common difference of that subarray (valid when leftLen[i] >= 2)
        int[] leftLen = new int[n];
        long[] leftDiff = new long[n];
        leftLen[0] = 1;

        int ans = 1;
        for (int i = 1; i < n; i++) {
            long diff = (long) nums[i] - nums[i - 1];
            if (i >= 2 && leftDiff[i - 1] == diff) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }
            leftDiff[i] = diff;
            ans = Math.max(ans, leftLen[i]);
        }

        // rightLen[i]: length of longest arithmetic subarray starting at i
        // rightDiff[i]: common difference of that subarray (valid when rightLen[i] >= 2)
        int[] rightLen = new int[n];
        long[] rightDiff = new long[n];
        rightLen[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            long diff = (long) nums[i + 1] - nums[i];
            if (i + 2 < n && rightDiff[i + 1] == diff) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
            rightDiff[i] = diff;
            ans = Math.max(ans, rightLen[i]);
        }

        // Extend an arithmetic subarray by 1 element at either end (by changing that neighbor)
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, leftLen[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, rightLen[i + 1] + 1);
            }
        }

        // Replace nums[i] to bridge nums[i - 1] and nums[i + 1]
        for (int i = 1; i + 1 < n; i++) {
            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                long d = span / 2;

                int leftCount = 1;
                if (i - 2 >= 0 && leftDiff[i - 1] == d) {
                    leftCount = leftLen[i - 1];
                }

                int rightCount = 1;
                if (i + 2 < n && rightDiff[i + 1] == d) {
                    rightCount = rightLen[i + 1];
                }

                ans = Math.max(ans, leftCount + 1 + rightCount);
            }
        }

        return ans;
    }
}