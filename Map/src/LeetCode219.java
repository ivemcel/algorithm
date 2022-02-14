import java.util.*;
import java.util.Map;

/**
 * @Author: ivem
 * @Date: 2021/11/14 12:25
 * @Description: TODO
 */
public class LeetCode219 {


    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            // 判断窗口内是否有重复元素
            if(set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);
            // 维护一个大小为k的滑动窗口，一直向右移动，如果set集合中的元素大于k
            if(set.size() > k){
                // 将nums中第i-k个位置处的元素从set集合中删除
                set.remove(nums[i - k]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {1,0,1,1};
        int k = 1;
        System.out.println(LeetCode219.containsNearbyDuplicate(nums, k));
    }
}
