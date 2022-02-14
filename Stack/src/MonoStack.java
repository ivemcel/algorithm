import java.util.Stack;
/**
 * @Author: ivem
 * @Date: 2022/1/9 16:49
 * @Description: TODO
 */
public class MonoStack {
    public int[] nextGreaterElement(int[] nums) {
       int[] res = new int[nums.length]; // 存放答案的数组
        Stack<Integer> stack = new Stack<>();
        // 倒着往栈里放
        for (int i = nums.length - 1; i >= 0; i--) {
            while (!stack.empty() && stack.peek()<= nums[i]) {
                // 栈不为空且栈顶元素小于当前元素就弹出栈顶元素，维护一个从栈底到栈顶的单调递增栈
                stack.pop();
            }
            // 大于nums[i]的next great number
            res[i] = stack.empty() ? -1 : stack.peek();
            stack.push(nums[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 4, 5, 3};
        MonoStack monoStack = new MonoStack();
        int[] ret = monoStack.nextGreaterElement(nums);
        for(int e : ret){
            System.out.print(e + " ");
        }

    }

}
