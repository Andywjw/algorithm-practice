package org.leetcode.sort;

import org.leetcode.dto.Instance;

/**
 * todo 没搞懂
 */
public class FindKthLargest {
    public int findKthLargest(int[] nums, int k) {
        return partitionSort(nums, 0, 1, nums.length-1, k);
    }

    public int partitionSort(int[] nums, int k, int l, int r, int num) {
        if (l == r) {
            return nums[num];
        }
        int lTemp = l;
        int  rTemp = r;
        int toSortedValue = nums[k];
        while (lTemp < rTemp) {
            while (nums[lTemp] <= toSortedValue && lTemp < rTemp) {
                lTemp++;
            }
            while (nums[rTemp] > toSortedValue && lTemp < rTemp) {
                rTemp--;
            }
            if (lTemp < rTemp) {
                swap(nums, lTemp, rTemp);
            }
        }
        if (nums[k] >= nums[lTemp]) {
            swap(nums, k,lTemp);
        }
        if (k > rTemp) {
            return partitionSort(nums, k, l, lTemp-1, num);
        } else {
            return partitionSort(nums, rTemp, rTemp+1, r, num);
        }
    }

    public void swap (int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

    public static void main(String[] args) {
        FindKthLargest quickSort = new FindKthLargest();
        quickSort.findKthLargest(Instance.getExampleArray1(), 1);
    }
}
