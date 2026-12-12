package org.leetcode.dp;

/**
 * todo 状态转移方程没弄明白
 */
public class MaxProduct {

    public int maxProduct(int[] nums) {
        int length = nums.length;
        int imax = 1, imin = 1, maxValue = Integer.MIN_VALUE;
        for (int i = 0; i < length; i++) {
            if (nums[i] < 0) {
                int temp = imin;
                imin = imax;
                imax = temp;
            }
            imax = Math.max(imax*nums[i], nums[i]);
            imin = Math.min(imin*nums[i], nums[i]);
            maxValue = Math.max(maxValue, imax);
        }
        return maxValue;
    }

    public static void main(String[] args) {
        MaxProduct maxProduct = new MaxProduct();
        int[] nums = new int[]{2,3,-2,4};
        int i = maxProduct.maxProduct(nums);
        System.out.println(i);
    }
}
