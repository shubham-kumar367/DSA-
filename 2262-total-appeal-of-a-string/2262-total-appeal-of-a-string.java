class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long ans = 0, curr = 0;

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';

            curr += i - last[index];
            ans += curr;
            last[index] = i;
        }

        return ans;
    }
}