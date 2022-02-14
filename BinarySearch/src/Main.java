/**
 * @Author: ivem
 * @Date: 2022/1/27 22:21
 * @Description: TODO
 */
public class Main {

    // 以mid长度截取木头, 查找能切成多少段
    public static int check(int[] nums, int mid) {
        int res = 0;
        for (int num : nums) {
            res += num / mid;
        }
        return res;
    }

    public static int cutWood(int[] nums, int k){
        int l = 1, r = 0;
        // 找到最大长度的木头
        for (int num : nums) {
            r = Math.max(r, num);
        }
        while (l < r) {
            // int mid = l + (r - l) / 2; // 向下取整
            int mid = r - (r - l) / 2; // 向上取整
            // 长度相等的木棒的长度mid越长，那么得到的木棒段数k越少
            // 这堆木棒切割为长度mid的木棒总个数小于k，说明这些相等长度的木棒mid大了,缩小右边界
            if (check(nums, mid) < k) {
                r = mid - 1;
            } else {
                l = mid;
            }
        }
        return l;
    }

    public static int findKthPositive(int[] arr, int k) {
        for(int i = 0; i < arr.length; i++){
            if(arr[i] <= k){
                k++;
            }
        }
        return k;
    }


    public static void main(String[] args) {
//        int[] nums = {4, 7, 2, 10, 5};
//        int target = 5;
//        System.out.println(cutWood(nums, target));
        int[] arr = {1,2,3,4};
        System.out.println(findKthPositive(arr, 2));
    }
}
