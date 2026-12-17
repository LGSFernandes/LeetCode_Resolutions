class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        java.util.Arrays.fill(left, 1);
        java.util.Arrays.fill(right, 1);

        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i > 1 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = Math.max(3, Math.max(
            java.util.Arrays.stream(left).max().getAsInt(),
            java.util.Arrays.stream(right).max().getAsInt()
        ));

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {
                    int d = diff / 2;

                    int a = 1;
                    int b = 1;

                    if (i > 1 && nums[i - 1] - nums[i - 2] == d) {
                        a = left[i - 1];
                    }

                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                        b = right[i + 1];
                    }

                    ans = Math.max(ans, a + b + 1);
                }
            }
        }

        return ans;
    }
}


public class exercise_3872 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        print(solution.longestArithmetic(new int[] {9, 7, 5, 10, 1}))
        print(solution.longestArithmetic(new int[] {1, 2, 6, 7}))
    }
}