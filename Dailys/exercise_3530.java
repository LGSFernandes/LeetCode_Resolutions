import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= 1 << u;
        }

        int size = 1 << n;
        int[] dp = new int[size];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                if ((mask & pre[v]) != pre[v]) {
                    continue;
                }

                int nextMask = mask | (1 << v);

                dp[nextMask] = Math.max(
                    dp[nextMask],
                    dp[mask] + score[v] * pos
                );
            }
        }

        return dp[size - 1];
    }
}


public class exercise_3530 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxProfit(2, new int[][] {{0, 1}}, new int[] {2, 3}));
        System.out.println(solution.maxProfit(3, new int[][] {{0, 1}, {0, 2}}, new int[] {1, 6, 3}));
    }
}
