class Solution {
    private static final long LIMIT = 2_000_000_000L;

    public int nthUglyNumber(int n, int a, int b, int c) {
        long lcmAB = lcmCapped(a, b);
        long lcmAC = lcmCapped(a, c);
        long lcmBC = lcmCapped(b, c);
        long lcmABC = lcmCapped(lcmAB, c);

        long left = 1;
        long right = LIMIT;

        while (left < right) {
            long mid = left + (right - left) / 2;

            long count = mid / a + mid / b + mid / c
                - mid / lcmAB
                - mid / lcmAC
                - mid / lcmBC
                + mid / lcmABC;

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    private long lcmCapped(long a, long b) {
        if (a > LIMIT || b > LIMIT) {
            return LIMIT + 1;
        }

        long quotient = a / gcd(a, b);

        if (quotient > LIMIT / b) {
            return LIMIT + 1;
        }

        return quotient * b;
    }
}


public class exercise_1201 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.nthUglyNumber(3, 2, 3, 5));
        System.out.println(solution.nthUglyNumber(4, 2, 3, 4));
        System.out.println(solution.nthUglyNumber(5, 2, 11, 13));
    }
}