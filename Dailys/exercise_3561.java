class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (
                stack.length() > 0 &&
                (Math.abs(stack.charAt(stack.length() - 1) - c) == 1 ||
                 Math.abs(stack.charAt(stack.length() - 1) - c) == 25)
            ) {
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(c);
            }
        }

        return stack.toString();
    }
}


public class exercise_3561 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.resultingString("abc"));
        System.out.println(solution.resultingString("adcb"));
        System.out.println(solution.resultingString("zadb"));
    }
}
