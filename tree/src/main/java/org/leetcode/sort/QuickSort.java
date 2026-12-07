package org.leetcode.sort;

import org.leetcode.dto.Instance;

import java.util.Arrays;

public class QuickSort {

    public void quickSort(int[] nums) {
        if (nums.length <= 1) {
            return;
        }
        partitionSort(nums, 0, 1, nums.length-1);
        Arrays.stream(nums).forEach(System.out::println);
    }

    public void partitionSort(int[] nums, int k, int l, int r) {
        if (l > r) {
            return;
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
        partitionSort(nums, k, l, lTemp-1);
        partitionSort(nums, rTemp, rTemp+1, r);
    }

    public void swap (int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

    public static void main(String[] args) {
        QuickSort quickSort = new QuickSort();
        quickSort.quickSort(Instance.getExampleArray1());
    }
}
