public class ArrayTools {

    public static void reverse(int[] nums, int leftIndex, int rightIndex){
        while (leftIndex < rightIndex){
            int temp = nums[leftIndex];
            nums[leftIndex] = nums[rightIndex];
            nums[rightIndex] = temp;
            leftIndex += 1;
            rightIndex -= 1;
        }
    }
    public static void printArray(int[] nums){
        for (int num:nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int k = 3;
        ArrayTools.reverse(nums, 0, nums.length-1);
        ArrayTools.printArray(nums);
        ArrayTools.reverse(nums, 0, k-1);
        ArrayTools.reverse(nums, k, nums.length-1);
        ArrayTools.printArray(nums);

    }
}
