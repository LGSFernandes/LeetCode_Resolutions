class Solution {
    public int minimumBuckets(String hamsters) {
        char[] state = hamsters.toCharArray();
        int buckets = 0;
        int n = state.length;

        for (int i = 0; i < n; i++) {
            if (state[i] == 'H') {
                if (i > 0 && state[i - 1] == 'B') {
                    continue;
                }

                if (i + 1 < n && state[i + 1] == '.') {
                    state[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && state[i - 1] == '.') {
                    state[i - 1] = 'B';
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}


public class exercise_2086 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.minimumBuckets("H..H"));
        System.out.println(solution.minimumBuckets(".H.H."));
        System.out.println(solution.minimumBuckets(".HHH."));
    }
}
