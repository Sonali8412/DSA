class Solution {
    public boolean isPowerOfFour(int n) {
        // 1. n must be positive
        // 2. n must be a power of two: (n & (n - 1)) == 0
        // 3. The single set bit must sit at an even 0-based bit index (mask 0x55555555)
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}