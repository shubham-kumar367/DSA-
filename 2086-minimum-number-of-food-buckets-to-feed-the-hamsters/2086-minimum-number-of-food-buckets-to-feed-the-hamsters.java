class Solution {
    public int minimumBuckets(String hamsterString) {
        char[] c = hamsterString.toCharArray();
        int n = c.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (c[i] != 'H') continue;

            // Already fed by a bucket on the left
            if (i > 0 && c[i - 1] == 'B') continue;

            // Prefer the right side
            if (i + 1 < n && c[i + 1] == '.') {
                c[i + 1] = 'B';
                count++;
            }
            // Otherwise use the left side
            else if (i > 0 && c[i - 1] == '.') {
                c[i - 1] = 'B';
                count++;
            }
            // No place to put a bucket
            else {
                return -1;
            }
        }
        return count;
    }
}