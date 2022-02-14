/**
 * @Author ivem
 * @Date Created in 2021/8/21 17:18
 * 给你一个数组nums和一个值val，你需要原地移除所有数值等于val的元素，并返回移除后数组的新长度。
 * 输入：nums = [3,2,2,3], val = 3
 * 输出：2, nums = [2,2]
 */
public class LeetCode27 {

    public static int removeElementBF(int[] nums, int val) {
        int n = nums.length;
        for(int i = 0; i < n; i++){
            // 发现需要移除的元素nums[i]，就将此元素后面的所有元素向前移动一位
            if(nums[i] == val){
                for(int j = i + 1; j < n; j++){
                    nums[j - 1] = nums[j];
                }
                i--;
                n--;
            }
        }
        return n;
    }

    /** val=3
     *        i
     *        ↓
     *  4, 3, 2, 3, 5
     *     ↑
     *     j
     */
    public static int removeElement(int[] nums, int val){
        int j = 0;
        // i指向当前将要处理的元素，j定位要赋值的位置
        for(int i = 0; i < nums.length; i++){
            // 如果nums[i]不是要删除的元素,将nums[i]放到nums[j]的位置
            if(nums[i] != val){
                nums[j] = nums[i];
                j++; // j移动到要删除的元素位置处
            }
        }
        return j;
    }


    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 3, 5};
        int n = LeetCode27.removeElement(nums, 3);
        System.out.println("n: " + n);
        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
    }

}
