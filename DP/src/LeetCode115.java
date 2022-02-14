/**
 * @Author: ivem
 * @Date: 2021/12/19 16:52
 * @Description: TODO
 */
public class LeetCode115 {
    public static int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        // dp[i][j]表示在s[0:i]的子序列中t[0:j]出现的个数。
        int[][] dp = new int[m + 1][n + 1];
        // dp[i][0]表示在s[0:i]的子序列中t[0](空字符串)出现的个数。
        for(int i = 0; i <= m; i++){
            dp[i][0] = 1;
        }
        // dp[0][j]表示在s[0]的子序列中t[0:j]出现的个数。
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                // s: xxxxi
                // t: yyyj
                if(s.charAt(i-1) == t.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] + dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        String s = "babgbag", t = "bag";
        System.out.println(LeetCode115.numDistinct(s, t));
    }
}
