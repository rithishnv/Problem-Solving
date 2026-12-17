class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = 2;
            if (i >= 2 &&
                (long) nums[i] - nums[i - 1] ==
                (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;
            if (i + 2 < n &&
                (long) nums[i + 1] - nums[i] ==
                (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }
        int ans = 1;
        for (int x : left) {
            ans = Math.max(ans, x);
        }
        ans = Math.min(n, ans + 1);
        for (int i = 1; i < n - 1; i++) {
            long diff = (long) nums[i + 1] - nums[i - 1];
            if (diff % 2 != 0) continue;
            diff /= 2;
            int l = 1;
            int r = 1;
            if (i >= 2 &&
                (long) nums[i - 1] - nums[i - 2] == diff) {
                l = left[i - 1];
            }
            if (i + 2 < n &&
                (long) nums[i + 2] - nums[i + 1] == diff) {
                r = right[i + 1];
            }
            ans = Math.max(ans, l + 1 + r);
        }
        return Math.min(ans, n);
    }
}