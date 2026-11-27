import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int NEG = Integer.MIN_VALUE;

        int[] dp = new int[budget + 1];
        Arrays.fill(dp, NEG);
        dp[0] = 0;

        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];

            int gain = 0;

            for (int j = 0; j < n; j++) {
                if (items[j][0] % factor == 0) {
                    gain++;
                }
            }

            int[] take = new int[budget + 1];
            Arrays.fill(take, NEG);

            for (int cost = price; cost <= budget; cost++) {
                if (dp[cost - price] != NEG) {
                    take[cost] = Math.max(
                        take[cost],
                        dp[cost - price] + gain
                    );
                }

                if (take[cost - price] != NEG) {
                    take[cost] = Math.max(
                        take[cost],
                        take[cost - price] + 1
                    );
                }
            }

            for (int cost = 0; cost <= budget; cost++) {
                dp[cost] = Math.max(dp[cost], take[cost]);
            }
        }

        int answer = 0;

        for (int value : dp) {
            answer = Math.max(answer, value);
        }

        return answer;
    }
}

public class exercise_3946 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maximumSaleItems(new int[][] {{6, 2}, {2, 6}, {3, 4}}, 9));
        System.out.println(solution.maximumSaleItems(new int[][] {{2, 4}, {3, 2}, {4, 1}, {6, 4}, {12, 4}}, 8));
    }
}
