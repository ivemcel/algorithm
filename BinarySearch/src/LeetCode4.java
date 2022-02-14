/**
 * @Author: ivem
 * @Date: 2022/1/26 17:36
 * @Description: TODO
 */
public class LeetCode4 {

    // 寻找两个有序数组中第k小的数
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int len1 = nums1.length;
        int len2 = nums2.length;
        int l = 0, r = len1;
        // median1：前一部分的最大值
        // median2：后一部分的最小值
        int median1 = 0, median2 = 0;

        while (l <= r) { // 一直循环找到一个最大的i满足A[i-1]≤B[j]
            // 前一部分包含 nums1[0 .. i-1] 和 nums2[0 .. j-1]
            // 后一部分包含 nums1[i .. len1-1] 和 nums2[j .. n-1]
            int i = (l + r) / 2; //二分法,i从区间中间开始
            int j = (len1 + len2 + 1) / 2 - i;//+1的操作将总数为奇数和偶数合并为一种情况

            // nums_im1, nums_i, nums_jm1, nums_j 分别表示 nums1[i-1], nums1[i], nums2[j-1], nums2[j]
            // 当一个数组不出现在前一部分时,对应的值为负无穷,就不会对前一部分的最大值产生影响
            int l1 = (i == 0 ? Integer.MIN_VALUE : nums1[i - 1]);
            // 当一个数组不出现在后一部分时,对应的值为正无穷,就不会对后一部分的最小值产生影响
            int l2 = (i == len1 ? Integer.MAX_VALUE : nums1[i]);
            int r1 = (j == 0 ? Integer.MIN_VALUE : nums2[j - 1]);
            int r2 = (j == len2 ? Integer.MAX_VALUE : nums2[j]);

            if (l1 <= r2) {
                median1 = Math.max(l1, r1);
                median2 = Math.min(l2, r2);
                l = i + 1;
            }
            else {
                r = i - 1;
            }
        }
        System.out.println("l:" + l);
        System.out.println("r:" + r);
        System.out.println("median1:" + median1);
        System.out.println("median2:" + median2);
        return (len1 + len2) % 2 == 0 ? (median1 + median2) / 2.0 : median1;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2};
        int[] nums2 = {4, 6};
        System.out.println(LeetCode4.findMedianSortedArrays(nums1, nums2));
    }

}
