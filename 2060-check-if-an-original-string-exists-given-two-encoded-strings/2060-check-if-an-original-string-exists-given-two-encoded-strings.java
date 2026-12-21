class Solution {
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        dp = new Boolean[s1.length() + 1][s2.length() + 1][2001];
        return solve(s1, s2, 0, 0, 0);
    }

    private boolean solve(String s1, String s2, int i, int j, int diff) {
        int n = s1.length(), m = s2.length();

        if (i == n && j == m)
            return diff == 0;

        if (dp[i][j][diff + 1000] != null)
            return dp[i][j][diff + 1000];

        if (diff <= 0 && i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';

                if (solve(s1, s2, k + 1, j, diff + num))
                    return dp[i][j][diff + 1000] = true;
            }
        }

        if (diff >= 0 && j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';

                if (solve(s1, s2, i, k + 1, diff - num))
                    return dp[i][j][diff + 1000] = true;
            }
        }

        if (diff > 0 && j < m && Character.isLetter(s2.charAt(j)))
            return dp[i][j][diff + 1000] =
                solve(s1, s2, i, j + 1, diff - 1);

        if (diff < 0 && i < n && Character.isLetter(s1.charAt(i)))
            return dp[i][j][diff + 1000] =
                solve(s1, s2, i + 1, j, diff + 1);

        if (diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            s1.charAt(i) == s2.charAt(j))
            return dp[i][j][diff + 1000] =
                solve(s1, s2, i + 1, j + 1, 0);

        return dp[i][j][diff + 1000] = false;
    }
}