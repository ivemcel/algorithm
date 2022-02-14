/**
 * @Author: ivem
 * @Date: 2022/1/24 12:15
 * @Description: TODO
 */
public class LeetCode162 {

    public static int findPeakElement(int[] nums) {
        int l = 0, r = nums.length - 1;
        while(l < r){
            int m = l + (r - l) / 2;
            if(nums[m] > nums[m+1]){
                r = m;
            }else{
                l = m + 1;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        int[] nums = {3, 1, 2};
        LeetCode162.findPeakElement(nums);
    }
}
