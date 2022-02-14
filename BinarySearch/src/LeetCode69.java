/**
 * @Author: ivem
 * @Date: 2022/1/26 15:29
 * @Description: TODO
 */
public class LeetCode69 {


    public static double mySqrt(int x) {
        if (x == 0) return 0;
        double C = x, x0 = x;
        while (true) {
            double xi = 0.5 * (x0 + C / x0);
            if (Math.abs(x0 - xi) < 1e-7) {
                break;
            }
            x0 = xi;
        }
        return x0;
    }

    public static double cubeRoot(int x) {
        if (x == 0) return 0;
        double C = x, x0 = x;
        while (true) {
            double xi = 1.0 / 3 * (2 * x0 + C / (x0 * x0));
            if (Math.abs(x0 - xi) < 1e-7) {
                break;
            }
            x0 = xi;
        }
        return x0;
    }

    public static void main(String[] args) {
        System.out.println(LeetCode69.mySqrt(2));
        System.out.println(LeetCode69.cubeRoot(2));
    }
}
