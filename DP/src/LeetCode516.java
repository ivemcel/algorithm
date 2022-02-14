/**
 * @Author: ivem
 * @Date: 2021/12/20 12:16
 * @Description: TODO
 */
public class LeetCode516 {

    public static int longestPalindromeSubseq1(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for(int i = n - 1; i >= 0; i--){
            //单个字符也是一个回文串
            dp[i][i] = 1;
            for(int j = i + 1; j < n; j++){
                if(s.charAt(i) == s.charAt(j)){
                    dp[i][j] = dp[i+1][j-1] + 2;
                }else{
                    dp[i][j] = Math.max(dp[i+1][j], dp[i][j-1]);
                }
            }
        }
        return dp[0][n-1];
    }

    public static int longestPalindromeSubseq(String s) {
        int n = s.length();
        // dp[i][j]表示s[i:j]最长回文子序列的长度
        int[][] dp = new int[n][n];
        for(int i = 0; i < n; i++){
            dp[i][i] = 1;
        }
        // 先遍历区间的长度
        for(int len = 1; len < n; len++){
            for(int i = 0; i + len < n; i++){
                int j = i + len;
                if(s.charAt(i) == s.charAt(j)){
                    dp[i][j] = dp[i+1][j-1] + 2;
                }else{
                    dp[i][j] = Math.max(dp[i+1][j], dp[i][j-1]);
                }
            }
        }
        return dp[0][n-1];
    }

    public static void main(String[] args) {
        String s = "cbbd";
        LeetCode516.longestPalindromeSubseq(s);
    }
}
