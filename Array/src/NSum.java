import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Author ivem
 * @Date Created in 2021/10/30 10:33
 * @Description N数之和
 */
public class NSum {


    public static int[] twoSum(int[] numbers, int target) {
        int l = 0, r = numbers.length - 1;
        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if (sum > target) {
                r--;
            } else if (sum < target) {
                l++;
            } else {
                return new int[]{l + 1, r + 1};
            }
        }
        return new int[]{-1, -1};
    }


    /* 注意：调用这个函数之前一定要先给 nums 排序 */
    public static List<List<Integer>> nSum(int[] nums, int n, int target){
        List<List<Integer>> res = new ArrayList<>();
        // 至少是 2Sum，且数组大小不应该小于 n
        if(n == 2){
            int l = 0, r = nums.length - 1;
            while (l < r){
                int sum = nums[l] + nums[r];
                if(sum < target){
                    l++;
                }else if(sum > target){
                    r--;
                }else {
                    List<Integer> twoSumResult = new ArrayList<>(Arrays.asList(nums[l], nums[r]));
                    if (!res.contains(twoSumResult)) {
                        res.add(twoSumResult);
                    }
                    l++;
                    r--;
                }
            }
        }else{
            // n > 2 时，递归计算(n-1)Sum的结果
            for (int i = 0; i < nums.length; i++) {
                List<List<Integer>> nSumResult = nSum(Arrays.copyOfRange(nums, i + 1, nums.length), n - 1,target - nums[i]);
                for (List<Integer> tempResult : nSumResult) {
                    // (n-1)Sum 加上nums[i]就是nSum
                    tempResult.add(nums[i]);
                    // 去重后添加到result
                    if (!res.contains(tempResult)) {
                        res.add(tempResult);
                    }
                }
            }
        }
        return res;
    }


    public static void main(String[] args) {
        int[] nums = {1,1,1,2,3};
        int target = 3;
        Arrays.sort(nums);
        List<List<Integer>> lists = NSum.nSum(nums, 3, target);
        for (List<Integer> list : lists) {
            System.out.print(list);
        }

    }

}
