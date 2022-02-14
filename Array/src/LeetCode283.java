import java.util.ArrayList;

/**
 * @Author ivem
 * @Date Created in 2021/8/22 15:22
 * 给定一个数组nums，编写一个函数将所有0移动到数组的末尾，同时保持非零元素的相对顺序。
 * 输入: [0,1,0,3,12]
 * 输出: [1,3,12,0,0]
 */
public class LeetCode283 {
    public static void moveZeroes(int[] nums) {
        int k = 0;
        // nums[0...k)中均为非零元素
        // 遍历到第i个元素后，保证[0...i]中的元素均为非零元素
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0){
                nums[k] = nums[i];
                k++;
            }
        }
        // 将nums剩余的位置赋值为0
        for (int i = k; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        LeetCode283.moveZeroes(nums);
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
