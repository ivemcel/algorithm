public class LeetCode33 {

    public static int findMin(int[] nums) {
        // 1 2 3 4 5  完全升序 minValue = nums[0]
        // 2 3 4 5 1  nums[m]>nums[r]，nums[m]肯定不是最小，去[m+1,r]中找最小值
        // 3 4 5 1 2
        // 4 5 1 2 3  nums[m]< nums[r]，nums[m]可能是解，去[l, m]
        // 5 1 2 3 4
        // 1 2 3 3 3  nums[m]=nums[r]，r--
        int l = 0, r = nums.length - 1;
        while(l < r){
            int m = l + (r - l) / 2;
            if(nums[m] > nums[r]){
                l = m + 1;
            }else if(nums[m] < nums[r]){
                // 右边界r对应的m可能是解，下一次查找范围是[l,m)
                r = m;
            }else {
                r--;
            }
        }
        // l=r时循环结束
        return l;
    }

    public static int binarySearch(int[] nums, int l, int r, int target){
        // 左边界l数组第一个元素的下标，右边界r是数组的长度，指向数组中最后一个元素的后一个元素
        // int l = 0, r = nums.length;
        while(l < r){
            int m = l + (r - l) / 2;
            if(nums[m] == target){
                return m;
            }else if(nums[m] < target){
                l = m + 1;
            }else {
                r = m;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {4,5,6,7,0,1,2};
        int target = 3;
        int p = LeetCode33.findMin(nums);
        System.out.println("p: " + p);
        int m = binarySearch(nums, 0, p, target);
        System.out.println("m: " + m);
        int n = binarySearch(nums, p, nums.length, target);
        System.out.println("n: " + n);
        System.out.println(Math.max(m, n));


    }
}
