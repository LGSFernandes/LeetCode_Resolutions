class Solution {
    public int minMoves(int[] nums) {
        int minValue = Integer.MAX_VALUE;
        long totalSum = 0;

        for (int num : nums) {
            minValue = Math.min(minValue, num);
            totalSum += num;
        }

        return (int) (totalSum - (long) nums.length * minValue);
    }
}


public class exercise_453 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.minMoves(new int[] {1, 2, 3}));
        System.out.println(solution.minMoves(new int[] {1, 1, 1}));
    }
}