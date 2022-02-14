import java.util.HashMap;

/**
 * @Author ivem
 * @Date Created in 2021/11/1 11:34
 * @Description 567. 字符串的排列
 * 给你两个字符串 s 和 t ，写一个函数来判断 s 是否包含 t 的排列。如果是，返回 true ；否则，返回 false 。
 * 输入：t = "ab" s = "eidbaooo"
 * 输出：true
 *
 * 输入：t= "ab" s = "eidboaoo"
 * 输出：false
 */


public class LeetCode567 {

    /**
     * s中是否存在一个子串，包含t的排列。t的排列是指包含t中所有字符且不包含其他字符
     */
    public boolean checkInclusion(String t, String s) {
        HashMap<Character, Integer> needMap = new HashMap<>();
        HashMap<Character, Integer> windowMap = new HashMap<>();
        // 统计t中各个字符个数
        for(char c: t.toCharArray()){
            needMap.put(c, needMap.getOrDefault(c, 0) + 1);
        }
        int l = 0, r = 0;
        int valid = 0;
        while (r < s.length()){
            char c = s.charAt(r);
            r++;
            // 进行窗口内数据的一系列更新
            if(needMap.containsKey(c)){
                windowMap.put(c, windowMap.getOrDefault(c, 0) + 1);
                // 判断窗口中该字符的个数和目标字符串中该字符的个数是否相等，相等则valid加一
                if(windowMap.get(c).equals(needMap.get(c))){
                    valid++;
                }
            }
            System.out.printf("window:[%d, %d)", l, r);
            System.out.println();
            // 判断左侧窗口是否要收缩
            while(r - l >= t.length()){
                if(valid == needMap.size())
                    return true;
                // d是将移出窗口的字符
                char d = s.charAt(l);
                l++;
                // 进行窗口内数据的一系列更新
                if(needMap.containsKey(d)){
                    if(windowMap.get(d).equals(needMap.get(d)))
                        valid--;
                    windowMap.put(d,windowMap.getOrDefault(d, 0) - 1);
                }
            }
        }
        return false;
    }

}
