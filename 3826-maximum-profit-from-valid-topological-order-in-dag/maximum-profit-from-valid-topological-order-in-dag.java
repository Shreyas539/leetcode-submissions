import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            prereq[v] |= (1 << u);
        }

        int fullMask = (1 << n);
        long[] dp = new long[fullMask];
        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;

            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) != 0) {
                    continue;
                }
                if ((mask & prereq[u]) == prereq[u]) {
                    int nextMask = mask | (1 << u);
                    long candidate = dp[mask] + (long) score[u] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[fullMask - 1];
    }
}
