import java.util.Arrays;

class Solution {
    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;
        int[] sa = buildSuffixArray(nums);

        int[] rank = new int[n];
        int[] lcp = new int[n];

        for (int i = 0; i < n; i++) {
            rank[sa[i]] = i;
        }

        int matched = 0;

        for (int i = 0; i < n; i++) {
            int r = rank[i];

            if (r == 0) {
                matched = 0;
                continue;
            }

            int j = sa[r - 1];

            while (i + matched < n && j + matched < n &&
                   nums[i + matched] == nums[j + matched]) {
                matched++;
            }

            lcp[r] = matched;

            if (matched > 0) {
                matched--;
            }
        }

        int answer = n;

        for (int r = 0; r < n; r++) {
            int maxLcp = lcp[r];

            if (r + 1 < n) {
                maxLcp = Math.max(maxLcp, lcp[r + 1]);
            }

            int candidate = maxLcp + 1;

            if (candidate <= n - sa[r]) {
                answer = Math.min(answer, candidate);
            }
        }

        return answer;
    }

    private int[] buildSuffixArray(int[] nums) {
        int n = nums.length;
        int N = n + 1;

        int maxValue = 0;
        for (int num : nums) {
            maxValue = Math.max(maxValue, num);
        }

        int alphabet = Math.max(N, maxValue + 1);

        int[] p = new int[N];
        int[] c = new int[N];
        int[] pn = new int[N];
        int[] cn = new int[N];
        int[] count = new int[alphabet];

        count[0]++;

        for (int num : nums) {
            count[num]++;
        }

        for (int i = 1; i < alphabet; i++) {
            count[i] += count[i - 1];
        }

        for (int i = N - 1; i >= 0; i--) {
            int value = (i == n) ? 0 : nums[i];
            p[--count[value]] = i;
        }

        int classes = 1;
        c[p[0]] = 0;

        for (int i = 1; i < N; i++) {
            int current = (p[i] == n) ? 0 : nums[p[i]];
            int previous = (p[i - 1] == n) ? 0 : nums[p[i - 1]];

            if (current != previous) {
                classes++;
            }

            c[p[i]] = classes - 1;
        }

        for (int length = 1; length < N; length <<= 1) {
            for (int i = 0; i < N; i++) {
                pn[i] = p[i] - length;

                if (pn[i] < 0) {
                    pn[i] += N;
                }
            }

            Arrays.fill(count, 0, classes, 0);

            for (int i = 0; i < N; i++) {
                count[c[pn[i]]]++;
            }

            for (int i = 1; i < classes; i++) {
                count[i] += count[i - 1];
            }

            for (int i = N - 1; i >= 0; i--) {
                int x = pn[i];
                p[--count[c[x]]] = x;
            }

            cn[p[0]] = 0;
            int newClasses = 1;

            for (int i = 1; i < N; i++) {
                int current = p[i];
                int previous = p[i - 1];

                if (c[current] != c[previous] ||
                    c[(current + length) % N] !=
                    c[(previous + length) % N]) {
                    newClasses++;
                }

                cn[current] = newClasses - 1;
            }

            int[] temp = c;
            c = cn;
            cn = temp;

            classes = newClasses;
        }

        return Arrays.copyOfRange(p, 1, N);
    }
}


public class exercise_3934 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.smallestUniqueSubarray(new int[] {3, 3, 3}));
        System.out.println(solution.smallestUniqueSubarray(new int[] {2, 1, 2, 3, 3}));
        System.out.println(solution.smallestUniqueSubarray(new int[] {1, 1, 2, 2, 1}));
    }
}
