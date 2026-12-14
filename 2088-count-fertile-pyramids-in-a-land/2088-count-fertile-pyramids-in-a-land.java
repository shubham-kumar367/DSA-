class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }

    public int count(int[][] grid, boolean down) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int count = 0;

        // Check downward or upward pyramids
        for (int i = down ? m - 1 : 0;
             down ? i >= 0 : i < m;
             i += down ? -1 : 1) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    int nextRow = down ? i + 1 : i - 1;

                    if (nextRow >= 0 && nextRow < m) {
                        int left = (j > 0) ? dp[nextRow][j - 1] : 0;
                        int middle = dp[nextRow][j];
                        int right = (j < n - 1) ? dp[nextRow][j + 1] : 0;

                        dp[i][j] = 1 + Math.min(left,
                                        Math.min(middle, right));
                    } else {
                        dp[i][j] = 1;
                    }

                    // Exclude the single cell
                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}
