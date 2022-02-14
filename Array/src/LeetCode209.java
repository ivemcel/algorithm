/**
 * @Author ivem
 * @Date Created in 2021/8/22 16:13
 * 给定一个含有n个正整数的数组和一个正整数target找出该数组中满足其和≥target的长度最小的连续子数组，并返回其长度。
 * 输入：target = 7, nums = [2,3,1,2,4,3]
 * 输出：2
 */
public class LeetCode209 {
    public static int minSubArrayLen(int target, int[] nums) {
        int j = 0;
        int sum = 0;
        int res = Integer.MAX_VALUE;
        //扩大右边界并更新窗口状态 //窗口区间为[j, i)
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            // 缩小左边界并更新窗口状态
            while (sum >= target){
                res = Math.min (res, i - j +1);
                sum -= nums[j];
                j++;
            }
        }
        return res == Integer.MAX_VALUE ? 0 : res;
    }



    public static void main(String[] args) {
        int[] nums = {2, 3, 1, 2, 4, 3};
        int ret = LeetCode209.minSubArrayLen(7, nums);
        System.out.println(ret);
    }
}
