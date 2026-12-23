class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long currentAppeal = 0;
        long totalAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            currentAppeal += i - last[c];
            last[c] = i;

            totalAppeal += currentAppeal;
        }

        return totalAppeal;
    }
}


public class exercise_2262 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.appealSum("abbca"));
        System.out.println(solution.appealSum("code"));
    }
}
