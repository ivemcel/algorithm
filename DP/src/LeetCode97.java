/**
 * @Author: ivem
 * @Date: 2021/12/19 15:13
 * @Description: TODO
 */
public class LeetCode97 {
    public static boolean isInterleave(String s1, String s2, String s3) {
        int l1 = s1.length(), l2 = s2.length(), l3 = s3.length();
        if (l1 + l2 != l3) {
            return false;
        }
        // dp[i][j]表示s1的前i个字符和s2的前j个字符能否构成s3的前i+j个字符。
        boolean[][] dp = new boolean[l1 + 1][l2 + 1];
        dp[0][0] = true;
        for (int i = 1; i <= l1; i++) {
            // dp[i][0]表示s1前i个字符能否构成s3的前i个字符。
            // dp[i][0]=true需要满足的条件为s1的前i−1个字符可以构成s3的前i−1字符也就是dp[i-1][0]=true，
            // 同时s1第i个字符等于s3的第i个字符,即s1[i - 1] == s3[i - 1]
            dp[i][0] = dp[i - 1][0] && s1.charAt(i - 1) == s3.charAt(i - 1);
        }
        for (int i = 1; i <= l2; i++) {
            // dp[0][i]表示s2前i个字符能否构成s3的前i个字符
            dp[0][i] = dp[0][i - 1] && s2.charAt(i - 1) == s3.charAt(i - 1);
        }
        for (int i = 1; i <= l1; i++) {
            for (int j = 1; j <= l2; j++) {
                // s1:xxxxi
                // s2:yyj
                // s1的最后一个字符和s3的最后一个字符相同，看s1的前i-1个字符和s2的前j个字符能否构成s3的前i+j-1个字符。
                // s2的最后一个字符和s3的最后一个字符相同，看s2的前j-1个字符和s1的前i个字符能否构成s3的前i+j-1个字符。
                dp[i][j] = (dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1)) ||
                        (dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1));
            }
        }
        return dp[l1][l2];
    }

    public static void main(String[] args) {
        String s1 = "aabcc";
        String s2 = "dbbca";
        String s3 = "aadbbcbcac";
        System.out.println(LeetCode97.isInterleave(s1, s2, s3));
    }
}
