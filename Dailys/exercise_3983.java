class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] prefix = new int[n + 1];
        java.util.Arrays.fill(prefix, -1);
        prefix[0] = 0;

        for (int k = 1; k <= n; k++) {
            if (prefix[k - 1] == -1) {
                continue;
            }

            int j = prefix[k - 1];

            while (j < m && t.charAt(j) != s.charAt(k - 1)) {
                j++;
            }

            if (j < m) {
                prefix[k] = j + 1;
            }
        }

        int[] suffix = new int[n + 1];
        java.util.Arrays.fill(suffix, -1);
        suffix[n] = m;

        for (int k = n - 1; k >= 0; k--) {
            if (suffix[k + 1] == -1) {
                continue;
            }

            int j = suffix[k + 1] - 1;

            while (j >= 0 && t.charAt(j) != s.charAt(k)) {
                j--;
            }

            if (j >= 0) {
                suffix[k] = j;
            }
        }

        if (prefix[n] != -1) {
            return true;
        }

        for (int k = 0; k < n; k++) {
            if (prefix[k] != -1 && suffix[k + 1] != -1) {
                if (prefix[k] < suffix[k + 1]) {
                    return true;
                }
            }
        }

        return false;
    }
}


public class exercise_3983 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.canMakeSubsequence("cat", "chat"));
        System.out.println(solution.canMakeSubsequence("plane", "apple"));
    }
}