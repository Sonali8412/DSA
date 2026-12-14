class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Standard pyramids: apex is topmost cell (r, c), grows downward
        int[][] pyr = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    pyr[r][c] = 0;
                } else if (r == m - 1 || c == 0 || c == n - 1) {
                    pyr[r][c] = 1;
                } else {
                    int downLeft = pyr[r + 1][c - 1];
                    int downRight = pyr[r + 1][c + 1];
                    int downCenter = pyr[r + 1][c];
                    pyr[r][c] = 1 + Math.min(downCenter, Math.min(downLeft, downRight));
                }
                if (pyr[r][c] > 1) {
                    total += pyr[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids: apex is bottommost cell (r, c), grows upward
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    inv[r][c] = 0;
                } else if (r == 0 || c == 0 || c == n - 1) {
                    inv[r][c] = 1;
                } else {
                    int upLeft = inv[r - 1][c - 1];
                    int upRight = inv[r - 1][c + 1];
                    int upCenter = inv[r - 1][c];
                    inv[r][c] = 1 + Math.min(upCenter, Math.min(upLeft, upRight));
                }
                if (inv[r][c] > 1) {
                    total += inv[r][c] - 1;
                }
            }
        }

        return total;
    }
}