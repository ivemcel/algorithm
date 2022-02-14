import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Author: ivem
 * @Date: 2021/12/12 19:01
 * @Description: TODO
 */
public class LeetCode1092 {

    public static String shortestCommonSupersequence(String str1, String str2) {
        int m = str1.length(), n = str2.length();
        int[][] dp = new int[m+1][n+1];
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(str1.charAt(i-1) == str2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] + 1;
                }else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        int i = m, j = n;
        StringBuilder res = new StringBuilder();
        while (i > 0 && j > 0){
            // dp[i][j]由dp[i-1][j-1]+1得来,也即是说str1[i]==str2[j]，说明当时在dp[i-1][j-1]的基础上加上str1[i](或者str2[j])
            if(str1.charAt(i-1) == str2.charAt(j-1)){
                res.append(str1.charAt(i-1));
                i--;
                j--;
            }else if(dp[i][j] == dp[i-1][j]){
                // 如果dp[i][j]是由dp[i-1][j]得来,也即是说str1[i]不是属于这个LCS的一部分，那么现在构造SCS的时候，先把它加上。
                //res.append(str1.charAt(i-1));
                i--;
            }else {
                // 如果dp[i][j]是由dp[i][j-1]得来,也即是说str2[j]不是属于这个LCS的一部分，那么现在构造SCS的时候，先把它加上。
                //res.append(str2.charAt(j-1));
                j--;
            }
        }
        while (i > 0){
            //res.append(str1.charAt(i-1));
            i--;
        }
        while (j > 0){
            //res.append(str2.charAt(j-1));
            j--;
        }
        return res.reverse().toString();
    }

    public static void main(String[] args) {
        String str1 = "abac", str2 = "cab";
        String s = LeetCode1092.shortestCommonSupersequence(str1, str2);
        System.out.println(s);
    }

}
