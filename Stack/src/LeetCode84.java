import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Stack;

/**
 * @Author: ivem
 * @Date: 2022/1/30 20:43
 * @Description: TODO
 */
public class LeetCode84 {

    public static int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(right, n);

        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!stack1.isEmpty() && heights[stack1.peek()] >= heights[i]) {
                stack1.pop();
            }
            left[i] = (stack1.isEmpty() ? -1 : stack1.peek());
            stack1.push(i);
        }

        for (int i = n-1; i >= 0; i--) {
            while (!stack2.isEmpty() && heights[stack2.peek()] >= heights[i]) {
                stack2.pop();
            }
            right[i] = (stack2.isEmpty() ? n : stack2.peek());
            stack2.push(i);
        }

        int ans = 0;
        for (int i = 0; i < n; ++i) {
            System.out.print(right[i] + " ");
            ans = Math.max(ans, (right[i] - left[i] - 1) * heights[i]);
        }
        return ans;
    }

    public static int largestRectangleArea2(int[] heights) {
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(right, n);

        Deque<Integer> stack = new ArrayDeque<Integer>();
        for (int i = 0; i < n; ++i) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                right[stack.peek()] = i;
                stack.pop();
            }
            left[i] = (stack.isEmpty() ? -1 : stack.peek());
            stack.push(i);
        }

        int ans = 0;
        for (int i = 0; i < n; ++i) {
            System.out.print(right[i] + " ");
            ans = Math.max(ans, (right[i] - left[i] - 1) * heights[i]);
        }
        return ans;
    }



    public static void main(String[] args) {
        int[] heights = {2,1,5,6,2,3};
        int ret = LeetCode84.largestRectangleArea(heights);
        System.out.println();
        System.out.println(ret);
    }


}
