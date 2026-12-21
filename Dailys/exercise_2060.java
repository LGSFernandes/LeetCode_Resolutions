import java.util.*;

class Solution {
    private String s1, s2;
    private int n, m;

    private Map<Integer, Boolean> memo;

    private static final int OFFSET = 10000;
    private static final int WIDTH = 20001;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        this.n = s1.length();
        this.m = s2.length();

        this.memo = new HashMap<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        int key = (i * 41 + j) * WIDTH + diff + OFFSET;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean result = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int value = 0;

            for (int k = i; k < Math.min(i + 3, n); k++) {
                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                value = value * 10 + s1.charAt(k) - '0';

                if (dfs(k + 1, j, diff + value)) {
                    result = true;
                    break;
                }
            }
        }

        if (!result && j < m && Character.isDigit(s2.charAt(j))) {
            int value = 0;

            for (int k = j; k < Math.min(j + 3, m); k++) {
                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                value = value * 10 + s2.charAt(k) - '0';

                if (dfs(i, k + 1, diff - value)) {
                    result = true;
                    break;
                }
            }
        }

        if (!result && diff > 0 && j < m
                && Character.isLetter(s2.charAt(j))) {
            result = dfs(i, j + 1, diff - 1);
        }

        if (!result && diff < 0 && i < n
                && Character.isLetter(s1.charAt(i))) {
            result = dfs(i + 1, j, diff + 1);
        }

        if (!result && diff == 0 && i < n && j < m) {
            if (Character.isLetter(s1.charAt(i))
                    && Character.isLetter(s2.charAt(j))
                    && s1.charAt(i) == s2.charAt(j)) {
                result = dfs(i + 1, j + 1, 0);
            }
        }

        memo.put(key, result);
        return result;
    }
}


public class exercise_2060 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.possiblyEquals("internationalization","i18n"));
        System.out.println(solution.possiblyEquals("l123e","44"));
        System.out.println(solution.possiblyEquals("a5b","c5b"));
    }
}
