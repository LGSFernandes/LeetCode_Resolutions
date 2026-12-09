class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];

        for (char[] mapping : mappings) {
            allowed[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                char target = sub.charAt(j);
                char current = s.charAt(i + j);

                if (target != current && !allowed[target][current]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}


public class exercise_2301 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.matchReplacement("fool3e7bar", "leet", new char[][] {{'e', '3'}, {'t', '7'}}));
        System.out.println(solution.matchReplacement("fooleetbar", "f00l", new char[][] {{'o', '0'}}));
        System.out.println(solution.matchReplacement("fooleetbar", "f00l", new char[][] {{'o', '0'}}));
    }
}
