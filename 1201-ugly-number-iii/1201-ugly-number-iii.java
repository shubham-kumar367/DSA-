
class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long low = 1;
        long high = 2000000000L;

        // Binary Search
        while (low < high) {

            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) {
                high = mid;  // Search in left half
            } else {
                low = mid + 1; // Search in right half
            }
        }

        return (int) low;
    }

    // Calculate GCD using Euclidean Algorithm
    public long gcd(long a, long b) {

        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    // Calculate LCM
    public long lcm(long a, long b) {

        return (a / gcd(a, b)) * b;
    }
}
