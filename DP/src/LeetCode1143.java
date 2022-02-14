/**
 * @Author: ivem
 * @Date: 2021/12/20 15:31
 * @Description: 最长公共子序列和最长公共字串
 */
public class LeetCode1143 {

    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m+1][n+1];
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(text1.charAt(i-1) == text2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] + 1;
                } else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        int i = m, j = n;
        StringBuilder res = new StringBuilder();
        while (i > 0 && j > 0){
            // text1[i]==text2[j]，说明当时是在dp[i-1][j-1]的基础上加上text1[i](或者text2[j])
            if(text1.charAt(i-1) == text2.charAt(j-1)){
                res.append(text1.charAt(i-1));
                i--;
                j--;
            }else if(dp[i][j] == dp[i-1][j]){
                // 说明dp[i][j]是由dp[i-1][j]得来,也即是说text1[i]不是属于这个LCS的一部分
                i--;
            }else {
                // 如果dp[i][j]是由dp[i][j-1]得来,也即是说text2[j]不是属于这个LCS的一部分
                j--;
            }
        }
        System.out.println(res.reverse());
        return dp[m][n];
    }

    public static int longestCommonSubstring(String text1, String text2){
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m+1][n+1];
        int max = 0;
        String res = "";
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(text1.charAt(i-1) == text2.charAt(j-1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    if(dp[i][j] > max){
                        max = dp[i][j];
                        res = text1.substring(i - max, max);
                    }
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        String str1 = "asdfas", str2 = "werasdfaswer";
        LeetCode1143.longestCommonSubsequence(str1, str2);
        LeetCode1143.longestCommonSubstring(str1, str2);
        int[] nums = { 3, 2, 4, 1};

    }
}
