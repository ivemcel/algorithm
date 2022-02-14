/**
 * @Author: ivem
 * @Date: 2022/1/31 17:40
 * @Description: TODO
 */
public class LeetCode42 {


    public static int trap(int[] height) {
        int l = 0, r = height.length - 1;
        int l_max = 0, r_max = 0;
        int res = 0;
        while (l < r) {
            l_max = Math.max(l_max, height[l]);
            r_max = Math.max(r_max, height[r]);
            // res += min(l_max, r_max) - height[i]
            if (l_max < r_max) {
                res += l_max - height[l];
                l++;
            } else {
                res += r_max - height[r];
                r--;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] height = {4,2,0,3,2,5};
        LeetCode42.trap(height);
    }
}
