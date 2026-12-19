class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int pos = 0;

        for (String word : words) {
            if (pos + word.length() > s.length()) {
                return false;
            }

            for (int j = 0; j < word.length(); j++) {
                if (s.charAt(pos + j) != word.charAt(j)) {
                    return false;
                }
            }

            pos += word.length();

            if (pos == s.length()) {
                return true;
            }
        }

        return false;
    }
}


public class exercise_1961 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(
            solution.isPrefixString(
                "iloveleetcode",
                new String[]{"i", "love", "leetcode", "apples"}
            )
        );
    }
}
