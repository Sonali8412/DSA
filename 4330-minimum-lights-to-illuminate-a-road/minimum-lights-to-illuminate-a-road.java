class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark intervals illuminated by existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Reconstruct coverage count via prefix sum
        int[] coverage = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            coverage[i] = running;
        }

        // 3. Greedily place additional bulbs covering [i, i + 2]
        int added = 0;
        int i = 0;
        while (i < n) {
            if (coverage[i] == 0) {
                added++;
                i += 3; // Bulb at i + 1 covers i, i + 1, and i + 2
            } else {
                i++;
            }
        }

        return added;
    }
}