import java.util.ArrayList;
import java.util.List;

/**
 * @Author: ivem
 * @Date: 2021/12/20 20:00
 * @Description: TODO
 */
public class LeetCode7 {

    public static int inverse(int x){
        long n = 0;
        while (x != 0){
            n = n * 10 + x % 10;
            x = x / 10;
        }
        return (int)n==n? (int)n:0;
    }

    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i]++;
            digits[i] = digits[i] % 10;
            if(digits[i] != 0)
                return digits;
        }
        //跳出for循环，说明数字全部是9
        digits = new int[digits.length + 1];
        digits[0] = 1;
        return digits;
    }

    public static double myPow(double x, int n) {
        double res = 1.0;
        for(int i = n; i != 0; i /= 2){
            if(i % 2 != 0){
                res *= x;
            }
            x *= x;
        }
        return  n < 0 ? 1 / res : res;
    }

    public static void main(String[] args) {
        // LeetCode7.inverse(12);
        int[] digits = {1, 2, 9};
        LeetCode7.plusOne(digits);
        double x = 3.0;
        int n = 3;
        LeetCode7.myPow(x, n);

    }
}
