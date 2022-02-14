/**
 * @Author ivem
 * @Date Created in 2021/8/22 12:32
 * 给你一个【有序】数组nums ，请你原地删除重复出现的元素，使每个元素只出现一次 ，返回删除后数组的新长度。
 * 输入：nums = [1,1,2]
 * 输出：2, nums = [1,2]
 */
public class LeetCode26 {

    /**
     *            i
     *  1 2 3 5 3 5
     *        j
     */
    public static int removeDuplicates(int[] nums) {
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if(j < 1 || nums[i] != nums[j - 1]){
                nums[j] = nums[i];
                j++; // 移动到要赋值的位置处
            }
        }
        return j;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 3, 5};
        int n = LeetCode26.removeDuplicates(nums);
        System.out.println("n: " + n);
        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
