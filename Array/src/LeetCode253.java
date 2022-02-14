import java.util.Arrays;

/**
 * @Author: ivem
 * @Date: 2022/1/8 10:32
 * @Description: TODO
 */
public class LeetCode253 {

    public static int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        int[] start = new int[n];
        int[] end = new int[n];
        // 把左端点和右端点拿出来
        for(int i = 0; i < n; i++){
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int res = 0, i = 0, j = 0;
        int count = 0;
        while(i < n && j < n){
            if(start[i] < end[j]){
                count++;
                i++;
            }else{
                count--;
                j++;
            }
            res = Math.max(res, count);
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] nums = {{0,30}, {5,10}, {15,20}};
        LeetCode253.minMeetingRooms(nums);
    }
}
