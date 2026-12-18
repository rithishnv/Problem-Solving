class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] p = new long[n + 1];
        long[] c = new long[n + 1];
        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 2);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long current = dp[j] + p[i] * (c[i] - c[j]);
                if (j > 0) {
                    current += (long) k * (c[n] - c[j]);
                }
                dp[i] = Math.min(dp[i], current);
            }
        }
        return dp[n] + (long) k * c[n];
    }
}