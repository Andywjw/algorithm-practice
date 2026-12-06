package org.leetcode.basicskills;

import org.leetcode.dto.Instance;

import java.util.*;

public class MonotonicStack {
    public int[] dailyTemperatures(int[] temperatures) {
        int length = temperatures.length;
        int[] moreyTemperatures = new int[length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < length; i++) {
            if (stack.isEmpty()) {
                stack.push(i);
                continue;
            }
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                Integer pop = stack.pop();
                moreyTemperatures[pop] = i - pop;
            }
            stack.push(i);
        }
        return moreyTemperatures;
    }

    public static void main(String[] args) {
        MonotonicStack monotonicStack = new MonotonicStack();
        int[] ints = monotonicStack.dailyTemperatures(Instance.getExampleArray1());
        Arrays.stream(ints).forEach(System.out::println);
    }
}
