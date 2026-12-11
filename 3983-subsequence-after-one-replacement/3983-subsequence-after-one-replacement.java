class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        if (m > n) return false;

        // left[i] is the earliest position matching s[i],
        // after matching s[0..i-1].
        int[] left = new int[m];
        int j = 0;

        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) j++;
            if (j == n) {
                left[i] = n; // No match for this character.
            } else {
                left[i] = j++;
            }
        }

        // right[i] is the latest position matching s[i],
        // before matching s[i+1..m-1].
        int[] right = new int[m];
        j = n - 1;

        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) {
                right[i] = -1; // No match for this character.
            } else {
                right[i] = j--;
            }
        }

        // Replace s[i] with t[k], where k lies between the matched
        // prefix and suffix.
        for (int i = 0; i < m; i++) {
            int prefixEnd = (i == 0) ? -1 : left[i - 1];
            int suffixStart = (i == m - 1) ? n : right[i + 1];

            if (prefixEnd < suffixStart - 1) {
                return true;
            }
        }

        return false;
    }
}