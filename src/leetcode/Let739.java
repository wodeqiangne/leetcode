package leetcode;

import java.util.Stack;

public class Let739 {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> q = new Stack<>();
//        int index = temperatures.length - 1;
        int[] result = new int[temperatures.length];
        for (int i = temperatures.length - 1; i >= 0; i--) {
            if (q.isEmpty()) {
                q.add(i);
                result[i] = 0;
            } else if (temperatures[q.peek()] > temperatures[i]) {
                result[i] = q.peek() - i;
                q.add(i);
            } else {
                while (!q.isEmpty() && temperatures[q.peek()] <= temperatures[i]) {
                    q.pop();
                }
                if (q.isEmpty()) {
                    result[i] = 0;
                } else {
                    result[i] = q.peek() - i;
                }
                q.add(i);

            }
        }
        return result;
    }
}
