import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);

        Map<Integer, Integer> dp = new HashMap<>();

        int answer = 1;

        for (int x : nums) {
            dp.put(x + 1, dp.getOrDefault(x, 0) + 1);
            dp.put(x, dp.getOrDefault(x - 1, 0) + 1);

            answer = Math.max(
                answer,
                Math.max(dp.get(x), dp.get(x + 1))
            );
        }

        return answer;
    }
}


public class exercise_3041 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxSelectedElements(new int[] {2, 1, 5, 1, 1}));
        System.out.println(solution.maxSelectedElements(new int[] {1, 4, 7, 10}));
    }
}