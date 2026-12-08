package org.leetcode.stack;

import java.util.*;

public class Q1190 {
    class Solution {
        public String reverseParentheses(String s) {
            StringBuilder sb = new StringBuilder();
            Deque<StringBuilder> deque = new ArrayDeque<>();
            for (int i = 0 ; i < s.length(); i++) {
                Character c = s.charAt(i);
                if (c.equals('(')) {
                    deque.push(new StringBuilder(sb));
                    sb.setLength(0);
                } else if (c.equals(')')) {
                    sb.reverse();
                    sb.insert(0,deque.pop());
                } else {
                    sb.append(c);
                }
            }
            return sb.toString();
        }
    }
}
