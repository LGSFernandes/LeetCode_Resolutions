import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int minPresses = Integer.bitCount(mask);

            if (minPresses > presses) {
                continue;
            }

            if ((presses - minPresses) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < Math.min(n, 6); i++) {
                int on = 1;

                if ((mask & 1) != 0) {
                    on ^= 1;
                }

                if ((mask & 2) != 0 && (i + 1) % 2 == 0) {
                    on ^= 1;
                }

                if ((mask & 4) != 0 && (i + 1) % 2 == 1) {
                    on ^= 1;
                }

                if ((mask & 8) != 0 && (i + 1) % 3 == 1) {
                    on ^= 1;
                }

                if (on == 1) {
                    state |= 1 << i;
                }
            }

            states.add(state);
        }

        return states.size();
    }
}


public class exercise_672 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.flipLights(1, 1));
        System.out.println(solution.flipLights(2, 1));
        System.out.println(solution.flipLights(3, 1));
    }
}
