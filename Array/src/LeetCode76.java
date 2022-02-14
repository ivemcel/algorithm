import java.util.HashMap;
import java.util.Map;

/***
 * @Author ivem
 * @Date Created in 2021/10/31 21:34
 * @Description 76. 最小覆盖子串
 * 给你一个字符串s、一个字符串t。返回s中涵盖t所有字符的最小子串。如果s中不存在涵盖t所有字符的子串，则返回空字符串"" 。
 * 输入：s = "ADOBECODEBANC", t = "ABC"
 * 输出："BANC"
 */
public class LeetCode76 {

    // 在s中找到包含t中全部字母的一个子串
    public static String minWindow(String s, String t) {
        // 将目标字符串的所有字符记录到needMap中
        HashMap<Character, Integer> needMap = new HashMap<Character, Integer>();
        HashMap<Character, Integer> windowMap = new HashMap<Character, Integer>();
        for (char c : t.toCharArray()) {
            // getOrDefault()获取指定key对应的value，如果找不到key，则返回设置的默认值。
            needMap.put(c, needMap.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry:needMap.entrySet()) {
            System.out.println("Key = " + entry.getKey() + ", Value = " + entry.getValue());
        }
        // 初始化窗口的左右边界，区间[left, right)是左闭右开的，初始情况下窗口没有包含任何元素：
        int l = 0, r = 0;
        // 记录窗口中满足needMap条件的字符个数
        int valid = 0;

        // 如果一个字符进入窗口，应该增加window计数器；如果一个字符将移出窗口的时候，应该减少window计数器；
        // 当valid满足need时应该收缩窗口；应该在收缩窗口的时候更新最终结果。

        // 记录最小覆盖子串的起始索引及长度
        int start = 0, len = Integer.MAX_VALUE;
        while (r < s.length()) {
            // c 是将移入窗口的字符
            char c = s.charAt(r);
            // 右移窗口
            r++;
            // 进行窗口内数据的一系列更新
            if (needMap.containsKey(c)) {
                windowMap.put(c, windowMap.getOrDefault(c, 0) + 1);
                // 判断窗口中该字符的个数和目标字符串中该字符的个数是否相等，相等则valid加一
                if(windowMap.get(c).equals(needMap.get(c))){
                    valid++;
                }
            }
            System.out.printf("window:[%d, %d)", l, r);
            System.out.println();
            // 判断左侧窗口是否要收缩
            while (valid == needMap.size()){
                // 在这里更新最小覆盖子串, right自增过一次
                if (r - l < len) {
                    start = l;
                    len = r - l;
                }
                // d是将移出窗口的字符
                char d = s.charAt(l);
                // 右移窗口
                l++;
                // 进行窗口内数据的一系列更新
                if (needMap.containsKey(d)) {
                    // 判断当前窗口中d字符的个数和目标字符串中d字符的个数是否相等
                    if (windowMap.get(d).equals(needMap.get(d))){
                        valid--;
                    }
                    windowMap.put(d, windowMap.getOrDefault(d, 0) - 1);
                }
            }
        }
        return len == Integer.MAX_VALUE ? "" : s.substring(start, start + len);
    }

    public static void main(String[] args) {
        String s = "EBBANCF";
        String t = "ABC";
        LeetCode76.minWindow(s, t);
//        HashMap<Character, Integer> needs = new HashMap<Character, Integer>();
//        String str = "keep walking！！！";
//        char[] charArray = str.toCharArray();
//        for (char c:charArray){
//            System.out.print(c + " ");
//            needs.put(c, needs.getOrDefault(c, 0) + 1);
//        }
//        for (Map.Entry<Character, Integer> entry:needs.entrySet()) {
//            System.out.println("Key = " + entry.getKey() + ", Value = " + entry.getValue());
//        }
    }
}
