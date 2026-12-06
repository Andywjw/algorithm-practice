package org.leetcode.basicskills;

import org.leetcode.dto.Instance;

import java.util.Arrays;

public class DP {
    public int[] dailyTemperatures(int[] temperatures) {
        int length = temperatures.length;
        int[] moreyTemperatures = new int[length];
        for (int i = 0; i < length; i++) {
            int temp = 0;
            for(int j = i+1; j < length; j++) {
                if (temperatures[i] < temperatures[j]) {
                    temp = j-i;
                    break;
                }
            }
            moreyTemperatures[i] = temp;
        }
        return moreyTemperatures;
    }

    public static void main(String[] args) {
        DP dp = new DP();
        int[] ints = dp.dailyTemperatures(Instance.getExampleArray1());
        Arrays.stream(ints).forEach(System.out::println);
    }
}
