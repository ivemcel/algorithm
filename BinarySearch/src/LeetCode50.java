/**
 * @Author: ivem
 * @Date: 2022/1/24 22:17
 * @Description: TODO
 */
public class LeetCode50 {
    public static double myPow(double x, int n) {
        if(x == 0.0f) return 0.0d;
        // int是32位转换为long64位，long数据取值范围是[-2^63,2^64-1]
        long k = n;
        double res = 1.0;
        if(k < 0) {
            x = 1 / x;
            k = -k;
        }
        while(k > 0) {
            if((k & 1) == 1){
                res *= x;
            }
            x *= x;
            k >>= 1;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(LeetCode50.myPow(3, 5));
    }
}
