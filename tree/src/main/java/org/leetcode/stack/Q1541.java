package org.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q1541 {
    public int minInsertions(String s) {
        int need = 0;
        int ans = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                need += 2;
                if (need % 2 == 1) {
                    need--;
                    ans++;
                }
            } else {
                need--;
                if (need < 0) {
                    ans++;
                    need += 2;
                }
            }
        }
        ans += need;
        return ans;
    }

    public static void main(String[] args) {
        String s = "))())(";
        Q1541 q1541 = new Q1541();
        System.out.println(q1541.minInsertions(s));
    }

}
