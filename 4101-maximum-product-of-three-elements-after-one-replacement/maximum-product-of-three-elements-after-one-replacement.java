class Solution {
    public long maxProduct(int[] nums) {
        long m1 = 0; // Largest absolute value
        long m2 = 0; // Second largest absolute value

        for (int num : nums) {
            long absVal = Math.abs((long) num);
            if (absVal >= m1) {
                m2 = m1;
                m1 = absVal;
            } else if (absVal > m2) {
                m2 = absVal;
            }
        }

        return m1 * m2 * 100000L;
    }
}