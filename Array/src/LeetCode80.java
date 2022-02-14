/**
 * @Author ivem
 * @Date Created in 2021/8/22 14:42
 * 给你一个【有序】数组nums ，请你原地删除重复出现的元素，使每个元素最多出现两次，返回删除后数组的新长度。
 * 输入：nums = [1,1,1,2,2,3]
 * 输出：5, nums = [1,1,2,2,3]
 */
public class LeetCode80 {
    public static int removeDuplicates(int[] nums) {
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if(j < 2 || nums[i] != nums[j - 2]){
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 3, 3, 5};
        int n = LeetCode80.removeDuplicates(nums);
        System.out.println("n: " + n);
        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
