import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 * @Author: ivem
 * @Date: 2022/1/29 21:13
 * @Description: TODO
 */
public class LeetCode496 {

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        // 倒着往栈里放
        for (int i = nums2.length - 1; i >= 0; i--) {
            while (!stack.empty() && stack.peek() <= nums2[i]) {
                // 栈不为空且栈顶元素小于当前元素就弹出栈顶元素，维护一个从栈底到栈顶的单调递增栈
                stack.pop();
            }
            // 大于nums[i]的next great number
            map.put(nums2[i], stack.empty() ? -1 : stack.peek());
            int val = stack.empty() ? -1 : stack.peek();
            System.out.println("Key = " + nums2[i] + ", Value = " + val);
            stack.push(nums2[i]);
        }
        int[] res = new int[nums1.length];
        for(int i = 0; i < nums1.length; i++){
            res[i] = map.getOrDefault(nums1[i], -1);
        }
        return res;
    }

    public static int[] nextGreaterElement(int[] nums) {
        int n = nums.length;
        int[] res = new int[n]; // 存放答案的数组
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < nums.length; i++) {
        //for (int i = nums.length - 1; i >= 0; i--) {
            while (!stack.empty() && stack.peek() >= nums[i]) {
                stack.pop();
            }
            res[i] = stack.empty() ? -1 : stack.peek();
            stack.push(nums[i]);
        }
        return res;
    }

    public static void nextGreaterElement2(int[] nums) {
        int n = nums.length;
        int[] res = new int[n]; // 每一个数左边第一个比它更小的数
        //Arrays.fill(right, n);
        Stack<Integer> stack = new Stack<>();
        //for (int i = 0; i < nums.length; i++) {
        for (int i = nums.length - 1; i >= 0; i--) {
            while (!stack.empty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            res[i] = stack.empty() ? -1 : stack.peek();
            stack.push(i);
        }
        for(int i : res){
            System.out.print(i + " ");
        }

    }

    public static void main(String[] args) {
       int[] nums1 = {4, 1, 2}, nums2 = {2,1,5,6,2,3};
       LeetCode496.nextGreaterElement2(nums2);

    }
}
