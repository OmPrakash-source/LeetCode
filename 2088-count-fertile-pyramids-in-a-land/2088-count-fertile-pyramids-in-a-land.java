
class Solution {
    int m, n;
    int[][] dp;

    int solve(int i, int j, int[][] grid) {

        if (i >= m || j < 0 || j >= n) return 0;
        if (grid[i][j] == 0) return 0;
        if (dp[i][j] != -1) return dp[i][j];

        return dp[i][j] = 1 + Math.min(solve(i + 1, j - 1, grid), Math.min( solve(i + 1, j, grid), solve(i + 1, j + 1, grid)));
    }

    // Inverse pyramid
    int solveInverse(int i, int j, int[][] grid) {

        if (i < 0 || j < 0 || j >= n) return 0;

        if (grid[i][j] == 0) return 0;

        if (dp[i][j] != -1) return dp[i][j];

        return dp[i][j] = 1 + Math.min(solveInverse(i - 1, j - 1, grid),Math.min(solveInverse(i - 1, j, grid),solveInverse(i - 1, j + 1, grid)));
    }

    public int countPyramids(int[][] grid) {

        m = grid.length;
        n = grid[0].length;

        dp = new int[m][n];
        int ans = 0;

        // Normal pyramids
        for (int i = 0; i < m; i++)
            Arrays.fill(dp[i], -1);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    ans += solve(i, j, grid) - 1;
                }
            }
        }

        // Inverse pyramids
        for (int i = 0; i < m; i++)
            Arrays.fill(dp[i], -1);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    ans += solveInverse(i, j, grid) - 1;
                }
            }
        }

        return ans;
    }
}
