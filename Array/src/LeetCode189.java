/**
 * @Author ivem
 * @Date Created in 2021/8/28 12:20
 * 给定一个数组，将数组中的元素向右移动 k 个位置，其中 k 是非负数。
 * 输入: nums = [1,2,3,4,5,6,7], k = 3
 * 输出: [5,6,7,1,2,3,4]
 */
public class LeetCode189 {
    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        int[] newArr = new int[n];
        for (int i = 0; i < n; i++) {
            newArr[(i + k) % n] = nums[i];
        }
        System.arraycopy(newArr,0 , nums,0, n);
    }

    public static void rotate2(int[] nums, int k){
        k = k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums,0,k-1);
        reverse(nums, k, nums.length - 1);
    }

    private static void reverse(int[] nums, int start, int end){
        while (start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1 ,2, 3, 4, 5, 6, 7};
//        LeetCode189.rotate(nums, 3);
//        for (int num: nums) {
//            System.out.println(num);
//        }
        LeetCode189.rotate2(nums, 3);
        for (int num: nums) {
            System.out.println(num);
        }

    }
}

