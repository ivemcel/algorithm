/**
 * @Author: ivem
 * @Date: 2021/12/20 09:55
 * @Description: TODO
 */
public class LeetCode1278 {

    public int palindromePartition(String s, int K) {
        int len = s.length();

        // 第一次动态规划
        // cost[i][j]的含义是：从i到j的子串转化为回文串最少要改变的字符数
        int[][] cost = new int[len][len];
        for (int j = 1; j < len; j++) {
            for (int i = j - 1; i >= 0; i--) {
                cost[i][j] = cost[i + 1][j - 1] + (s.charAt(i) == s.charAt(j) ? 0 : 1);
            }
        }

        // 第二次动态规划（升阶的区间dp）
        // dp[i][k]的含义是：从0到i的子串，被切割为k段回文子串，最少要改变的字符数
        int[][] dp = new int[len][K];
        for (int i = 0; i < len; i++) {
            dp[i][0] = cost[0][i];
        }
        for (int i = 0; i < len; i++) {
            for (int k = 1; k < K; k++) {
                dp[i][k] = Integer.MAX_VALUE;
                for (int j = k; j <= i; j++) {
                    dp[i][k] = Math.min(dp[i][k], dp[j - 1][k - 1] + cost[j][i]);
                }
            }
        }
        return dp[len - 1][K - 1];
    }

    public int helper(String s, int l, int r){
        int count = 0;
        while(l < r){
            if(s.charAt(l) != s.charAt(r))
                count++;
            l++;
            r--;
        }
        return count;
    }

    public static void main(String[] args) {

    }
}
