class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = right[n - 1] = 1;
        left[1] = right[n - 2] = 2;

        for (int i = 2; i < n; i++) {
            left[i] = nums[i] - nums[i - 1] ==
                      nums[i - 1] - nums[i - 2]
                      ? left[i - 1] + 1 : 2;
        }

        for (int i = n - 3; i >= 0; i--) {
            right[i] = nums[i + 1] - nums[i] ==
                       nums[i + 2] - nums[i + 1]
                       ? right[i + 1] + 1 : 2;
        }

        int ans = Math.max(left[n - 2], right[1]) + 1;

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 != 0) continue;

            int d = diff / 2;
            int l = 1, r = 1;

            if (i >= 2 && nums[i - 1] - nums[i - 2] == d)
                l = left[i - 1];

            if (i + 2 < n && nums[i + 2] - nums[i + 1] == d)
                r = right[i + 1];

            ans = Math.max(ans, l + r + 1);
        }

        return ans;
    }
}