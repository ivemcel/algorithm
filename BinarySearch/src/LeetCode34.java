public class LeetCode34 {


    // 找>=target的最小值索引
    public static int leftBound(int[] nums, int target){
        int l = 0, r = nums.length;
        // 在data[l, r)寻找>=target的第一个位置
        while(l < r){
            int m = l + (r - l) /2;
            if(nums[m] >= target){
                // 此时右边界r对应的mid可能是一个解
                r = m;
            }else{
                // mid和mid左边的索引对应的元素肯定不是解
                l = m + 1;
            }
        }
        return l;
    }

    // 找<=target的最大值索引
    public static int rightBound(int[] nums, int target){
        int l = 0, r = nums.length;
        // 在data[l, r)寻找<=target的右侧边界
        while(l < r){
            int m = l + (r - l) /2;
            if(nums[m] <= target){
                l = m + 1;
            }else{
                r = m;
            }
        }
        return l-1;
    }

    public int[] searchRange(int[] nums, int target) {
        int left = leftBound(nums, target);
        if(left == nums.length || nums[left] != target){
            return new int[]{-1, -1};
        }
        int right = leftBound(nums, target + 1);
        return new int[]{left, right - 1};
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        System.out.println(LeetCode34.leftBound(nums, target));
        System.out.println(LeetCode34.leftBound(nums, target + 1)-1);
        System.out.println(LeetCode34.rightBound(nums, target));
    }

}
