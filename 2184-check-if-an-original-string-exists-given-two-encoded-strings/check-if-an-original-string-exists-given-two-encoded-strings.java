class Solution {
    private Boolean[][][] memo;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        memo = new Boolean[m + 1][n + 1][2 * OFFSET + 1];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int m = s1.length();
        int n = s2.length();

        if (i == m && j == n) {
            return diff == 0;
        }

        int memoIdx = diff + OFFSET;
        if (memoIdx < 0 || memoIdx >= memo[0][0].length) {
            return false;
        }
        if (memo[i][j][memoIdx] != null) {
            return memo[i][j][memoIdx];
        }

        boolean res = false;

        // 1. If s1 is ahead (diff > 0), consume from s2
        if (diff > 0 && j < n) {
            if (Character.isDigit(s2.charAt(j))) {
                int val = 0;
                for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                    val = val * 10 + (s2.charAt(k) - '0');
                    if (dfs(s1, s2, i, k + 1, diff - val)) {
                        res = true;
                        break;
                    }
                }
            } else {
                res = dfs(s1, s2, i, j + 1, diff - 1);
            }
        }
        // 2. If s2 is ahead (diff < 0), consume from s1
        else if (diff < 0 && i < m) {
            if (Character.isDigit(s1.charAt(i))) {
                int val = 0;
                for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                    val = val * 10 + (s1.charAt(k) - '0');
                    if (dfs(s1, s2, k + 1, j, diff + val)) {
                        res = true;
                        break;
                    }
                }
            } else {
                res = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }
        // 3. Aligned (diff == 0): match letters or branch on numbers from either string
        else {
            if (i < m && Character.isDigit(s1.charAt(i))) {
                int val = 0;
                for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                    val = val * 10 + (s1.charAt(k) - '0');
                    if (dfs(s1, s2, k + 1, j, val)) {
                        res = true;
                        break;
                    }
                }
            }
            if (!res && j < n && Character.isDigit(s2.charAt(j))) {
                int val = 0;
                for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                    val = val * 10 + (s2.charAt(k) - '0');
                    if (dfs(s1, s2, i, k + 1, -val)) {
                        res = true;
                        break;
                    }
                }
            }
            if (!res && i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        memo[i][j][memoIdx] = res;
        return res;
    }
}
