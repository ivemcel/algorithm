import java.util.Arrays;

public class BinarySearch {
    public static int search(int[] data, int target){
        return search(data, 0, data.length - 1, target);
    }

    private static int search(int[] nums, int l, int r, int target){
        // 递归终止条件
        if(l > r) return -1;
        int m = l + (r - l) / 2;
        if(nums[m] == target)
            return m;
        if(nums[m] < target)
            return search(nums, m + 1, r, target);
        return search(nums,l, m - 1, target);
    }


    public static int binarySearch(int[] nums, int target){
        int l = 0, r = nums.length - 1;
        // 在data[l,r]查找target
        while (l <= r){
            int m = l + (r - l) / 2;
            if(nums[m] == target){
                return m;
            }
            else if(nums[m] < target){ // 向右边找
                l = m + 1;
            }
            else{
                r = m - 1;
            }
        }
        return -1;
    }


    public static int binarySearch2(int[] nums, int target){
        int l = 0, r = nums.length;
        // 在data[l,r]查找target
        while (l < r){
            int m = l + (r - l) / 2;
            if(nums[m] == target)
                return m;
            else if(nums[m] < target)
                l = m + 1;
            else
                r = m;
        }
        return -1;
    }

    // 在data[l, r]寻找大于target的最小值的索引
    public static int upper(int[] nums, int target){
        int l = 0, r = nums.length - 1;
        while (l <= r){
            int m = l + (r - l) / 2;
            if(nums[m] > target){
                r = m - 1;
            }else {
                l = m + 1;
            }
        }
        // 虽然在循环l<=r取不到这个解，但在l>r时循环结束，此时l=mid可以取到mid这种解
        return l;
    }

    // 在nums[l, r)寻找大于target的最小值的索引
    public static int upper2(int[] nums, int target){
        int l = 0, r = nums.length;
        while (l < r){
            int m = l + (r - l) / 2;
            // nums[m] > target说明此时nums[m]可能是解，但不一定是最小的，
            // 所以下一次应在左侧区间[l,m)继续查找target
            if(nums[m] > target){
                r = m;
            }else {
                // mid和mid左边的索引对应的元素肯定不是解
                l = m + 1;
            }
        }
        // 虽然在循环l<r取不到这个解，但在l=r时循环结束，可以取到r=mid这种解
        return l;
    }

    // 查找target在数组中的最后一个位置(最大索引)，没有则返回其upper值
    public static int upperCeil(int[] nums, int target){
        return upper(nums, target) - 1;
    }

    // 查找target在数组中的起始位置(最小索引)，没有则返回其upper值.==>大于等于target的最小索引
    public static int lowerCeil(int[] nums, int target){
        return upper(nums, target - 1);
    }




    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 3, 3, 5};
//        for (int i = 0; i < 6; i++) {
//            System.out.print(BinarySearch.leftBound(arr, i) + " ");
//        }
        int[] nums = {5, 7, 7, 7, 8, 10};
        System.out.print(BinarySearch.upper(nums, 17777));


    }

}
