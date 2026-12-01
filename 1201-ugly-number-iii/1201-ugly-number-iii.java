class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;

        long lcmAB = lcm(la, lb);
        long lcmBC = lcm(lb, lc);
        long lcmAC = lcm(la, lc);
        long lcmABC = lcm(lcmAB, lc);

        long low = 1;
        long high = 2_000_000_000L; // Problem constraint guarantees answer <= 2 * 10^9

        while (low < high) {
            long mid = low + (high - low) / 2;
            if (countUgly(mid, la, lb, lc, lcmAB, lcmBC, lcmAC, lcmABC) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }
    private long countUgly(
            long x,
            long a,
            long b,
            long c,
            long lcmAB,
            long lcmBC,
            long lcmAC,
            long lcmABC
    ) {
        return (x / a) + (x / b) + (x / c)
                - (x / lcmAB) - (x / lcmBC) - (x / lcmAC)
                + (x / lcmABC);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        if (x == Long.MAX_VALUE || y == Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        long g = gcd(x, y);
        long quotient = x / g;
        if (quotient > Long.MAX_VALUE / y) {
            return Long.MAX_VALUE;
        }
        return quotient * y;
    }
}