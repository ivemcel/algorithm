/**
 * @Author: ivem
 * @Date: 2021/12/11 22:31
 * @Description: TODO
 */
public class LeetCode1289 {

    public static int minFallingPathSum(int[][] grid) {
        // arr是方阵，行数等于列数
        int n = grid.length;
        int[][] dp = new int[n][n];
        // 初始化首行的路径和
        for(int i = 0; i < n; i++){
            dp[0][i] =  grid[0][i];
        }
        // 从第二行开始
        for(int i = 1; i < n; i++){
            for(int j = 0; j < n; j++){
                // dp[i][j]表示目前停留在(i,j)上的最小的路径和
                // dp[i][j] = min(dp[i - 1][j']) + arr[i][j] 其中 j != j'
                dp[i][j] = Integer.MAX_VALUE;
                // 枚举上一行的每个列下标
                for(int k = 0; k < n; k++){
                    // 列下标和
                    if(j != k){
                        dp[i][j] = Math.min(dp[i][j], dp[i-1][k] + grid[i][j]);
                    }
                }
            }
        }
        // 在所有的 dp[n - 1][i] 中取最小值
        int res = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            res = Math.min(res, dp[n-1][i]);
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3},{4, 5, 6}, {7, 8, 9}};
        LeetCode1289.minFallingPathSum(arr);
    }
}
