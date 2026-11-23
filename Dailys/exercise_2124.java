class Solution {
    public boolean checkString(String s) {
        boolean seenB = false;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            if (current == 'b') {
                seenB = true;
            } else if (seenB) {
                return false;
            }
        }

        return true;
    }
}


public class exercise_2124 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.checkString("aaabbb"));
        System.out.println(solution.checkString("abab"));
        System.out.println(solution.checkString("bbb"));
    }
}
