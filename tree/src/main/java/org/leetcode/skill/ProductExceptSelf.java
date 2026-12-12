package org.leetcode.skill;

import java.util.Arrays;

/**
 * todo 左右遍历
 */
public class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int length = nums.length;
        int[] productExceptSelfNum = new int[length];
        productExceptSelfNum[0] = 1;
        for (int i = 1; i < length; i++) {
            productExceptSelfNum[i] = nums[i-1] * productExceptSelfNum[i-1];
        }
        int r = 1;
        for (int i = length-1; i >= 0; i--) {
            productExceptSelfNum[i] = productExceptSelfNum[i] * r;
            r = r * nums[i];
        }
        return productExceptSelfNum;
    }

    public static void main(String[] args) {
        int[] nums  = new int[]{1,2,3,4};
        ProductExceptSelf productExceptSelf = new ProductExceptSelf();
        int[] ints = productExceptSelf.productExceptSelf(nums);
        Arrays.stream(ints).forEach(System.out::println);
    }
}
