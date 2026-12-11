
import java.util.ArrayDeque;
import java.util.Deque;

public class DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] report = new int[temperatures.length];
        stack.add(0);
        for (int i = 1; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                report[stack.peek()] = i - stack.peek();
                stack.pop();
            }
            stack.push(i);
        }

        return report;
    }
}
