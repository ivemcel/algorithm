import java.util.Arrays;

/**
 * @Author: ivem
 * @Date: 2022/1/7 23:33
 * @Description: TODO
 */
public class LeetCode252 {

    public static boolean canAttendMeetings(int[][] intervals) {
        // 思路是按照开始时间对会议进行排序。接着依次遍历会议，检查它是否在下个会议开始前结束。
        Arrays.sort(intervals, (a, b) -> a[0] -b[0]);
        for (int i = 0; i < intervals.length - 1; i++) {
            if (intervals[i][1] > intervals[i + 1][0])
                return false;
        }
        return true;
    }


    public static void main(String[] args) {
        int[][] intervals = {{0,3}, {5,10}, {15,20}};
        boolean b = LeetCode252.canAttendMeetings(intervals);
        System.out.println(b);

    }
}
