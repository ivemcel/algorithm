/**
 * @Author: ivem
 * @Date: 2022/1/25 15:51
 * @Description: TODO
 */
public class LeetCode410 {

    // 在每个子数组和不超过maxSum的条件下，计算nums至少可以被分割成几个子数组
    public static int split(int[] nums, int maxSum){
        // 至少可以分割的子数组数量
        int count = 1;
        // 记录每个子数组的元素和
        int sum = 0;
        for(int num : nums){
            // 如果当前子数组和大于maxSum，则这个子数组不能再添加元素了
            if(sum + num > maxSum){
                sum = num;
                count++;
            }else{
                // 当前子数组和还没达到maxSum，还可以添加元素
                sum += num;
            }
        }
        return count;
    }

    public static int splitArray(int[] nums, int m) {
        int max = 0, sum = 0;
        int n = nums.length;
        for(int num : nums){
            max = Math.max(max, num);
            sum += num;
        }
        // 左指针对应每个单独的元素构成一个子数组， 右指针对应所有元素构成一个子数组。
        int l = max, r = sum;
        // 在闭区间[l, r)中搜索一个最小的maxSum，使得split(nums, maxSum)恰好等于m
        while(l < r){
            int mid = l + (r - l) / 2;
            int cnt = split(nums, mid);
            // 分割数多了，说明「子数组各自和的最大值」太小，将mid调大
            if(cnt > m){
                l = mid + 1;
            }else{
                // cnt<=m
                r = mid;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        int[] nums = {7,2,5,10,8};
        System.out.println(LeetCode410.splitArray(nums, 2));
    }

}
