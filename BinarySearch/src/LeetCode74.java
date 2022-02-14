public class LeetCode74 {

    public static boolean searchMatrix(int[][] matrix, int target) {
        // 1   3  5  7
        // 10 11 16 20
        // 23 30 34 60
        // 一共有m个一维数组，n是一维数组中的元素个数（每一行的元素个数）
        int m = matrix.length, n = matrix[0].length;
        int l = 0, r = m * n - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            int x = matrix[mid / n][mid % n];
            if (x < target) {
                l = mid + 1;
            } else if (x > target) {
                r = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
//        int[][] arr = new int[][]{{1,2},{3,4,5,6},{7,8,9}};
//        // 外循环遍历有多少个一维数组
//        for (int i = 0; i < arr.length; i++) {
//            // 内循环遍历每一个一维数组的元素
//            for (int j = 0; j < arr[i].length; j++) {
//                System.out.print(arr[i][j] + " ");
//            }
//        }
        int[][] nums = {{1,3,5,7},{10,11,16,20}, {23,30,34,60}};
        System.out.println(LeetCode74.searchMatrix(nums, 9));

    }
}
