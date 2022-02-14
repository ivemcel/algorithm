import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @author: ivem
 * @date: 2021/11/7 12:43 下午
 * @description: 438.找到字符串中所有字母异位词
 * 给定两个字符串s和p，找到s中所有p的异位词的子串，返回这些子串的起始索引。不考虑答案输出的顺序。
 * 异位词 指由相同字母重排列形成的字符串（包括相同的字符串）。
 * 输入: s = "cbaebabacd", p = "abc"
 * 输出: [0,6]
 * 解释:
 * 起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
 * 起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
 *
 */
public class LeetCode438 {

    /**
     * 567——>438
     * 输入一个串S，一个串T，找到S中所有T的排列，返回它们的起始索引。
     */
    public List<Integer> findAnagrams(String s, String t) {
        HashMap<Character, Integer> needMap = new HashMap<>();
        HashMap<Character, Integer> windowMap = new HashMap<>();
        for(char c: t.toCharArray()){
            needMap.put(c, needMap.getOrDefault(c, 0) + 1);
        }
        int l = 0, r = 0;
        int valid = 0;
        List<Integer> res = new ArrayList<>();
        while(r < s.length()){
            char c = s.charAt(r);
            r++;
            if(needMap.containsKey(c)){
                windowMap.put(c, windowMap.getOrDefault(c,0) + 1);
                if(windowMap.get(c).equals(needMap.get(c)))
                    valid++;
            }
            System.out.printf("window:[%d, %d]", l, r);
            System.out.println();
            while (r - l >= t.length()){
                if(valid == needMap.size()){
                    res.add(l);
                }
                char d = s.charAt(l);
                l++;
                if(needMap.containsKey(d)){
                    if(windowMap.get(d).equals(needMap.get(d)))
                        valid--;
                    windowMap.put(d, windowMap.getOrDefault(d,0) - 1);
                }
            }
        }
        return res;
    }

    public static int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> windowMap = new HashMap<>();
        int l = 0, r = 0, res = 0;
        while(r < s.length()){
            char c = s.charAt(r);
            r++;
            windowMap.put(c, windowMap.getOrDefault(c, 0) + 1);
            System.out.printf("window:[%d, %d]", l, r);
            System.out.println();
            while(windowMap.get(c) > 1){
                char d = s.charAt(l);
                l++;
                windowMap.put(d, windowMap.getOrDefault(d, 0) - 1);
            }
            res =  Math.max(res, r - l);
        }
        return res;
    }



    public static void main(String[] args) {
        String s = "abcabcbb";
        LeetCode438.lengthOfLongestSubstring(s);
    }
}
