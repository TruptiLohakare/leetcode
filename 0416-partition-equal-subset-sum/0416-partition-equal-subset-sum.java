class Solution {

    Boolean[][] dp;

    public boolean canPartition(int[] nums) {

        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        // If sum is odd, equal partition is impossible
        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        dp = new Boolean[nums.length][target + 1];

        return solve(nums, target, 0);
    }

    public boolean solve(int[] nums, int target, int idx) {

        // Base case: target achieved
        if (target == 0) {
            return true;
        }

        // Base case: invalid target or no elements left
        if (target < 0 || idx >= nums.length) {
            return false;
        }

        // Return memoized result
        if (dp[idx][target] != null) {
            return dp[idx][target];
        }

        // Include current element
        boolean include = solve(nums, target - nums[idx], idx + 1);

        // Exclude current element
        boolean exclude = solve(nums, target, idx + 1);

        // Store and return result
        dp[idx][target] = include || exclude;

        return dp[idx][target];
    }
}