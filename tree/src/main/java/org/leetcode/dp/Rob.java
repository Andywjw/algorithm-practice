package org.leetcode.dp;

public class Rob {
    public int rob(int[] nums) {
        int length = nums.length;
        int maxValue = 0;
        if (length == 0) {
            return 0;
        }
        if (length == 1) {
            return nums[0];
        }
        if (length == 2) {
            return Math.max(nums[0], nums[1]);
        }
        int[] dp = new int[length];
        dp[0] = nums[0];
        dp[1] = nums[1];
        dp[2] = Math.max(nums[0]+nums[2], nums[1]);
        maxValue = Math.max(Math.max(dp[0], dp[1]),dp[2]);
        for (int i = 3; i < length; i++) {
            dp[i] = Math.max(Math.max(dp[i-1], dp[i-2] + nums[i]),dp[i-3] + nums[i]);
            maxValue = Math.max(dp[i], maxValue);
        }
        return maxValue;
    }

    public static void main(String[] args) {
        int[] num1 = new int[]{1,2,3,1};
        int[] num2 = new int[]{2,7,9,3,1};
        int[] num3 = new int[]{2,1,1,2};
        Rob rob = new Rob();
        int maxValue = rob.rob(num3);
        System.out.println(maxValue);
    }
}
