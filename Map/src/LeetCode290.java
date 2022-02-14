import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: ivem
 * @Date: 2021/11/13 21:53
 * @Description: TODO
 */
public class LeetCode290 {
    public static boolean wordPattern(String pattern, String str) {
        String[] words = str.split(" ");
        if (words.length != pattern.length()) return false;
        HashMap<Object, Integer> map = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            System.out.print(words[i] + " ");
            // 如果key不存在，插入成功，返回null；如果key存在，返回之前对应的value。
            if(map.put(pattern.charAt(i), i) != map.put(words[i], i))
                return false;
        }
        return true;
    }

    public static boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Object, Integer> map = new HashMap<>();
        for(Integer i = 0; i < s.length(); i++){
            char c1 = s.charAt(i);
            String c2 = t.charAt(i) +"";
            // map.put(key,value),如果以前没有该key值会返回null；如果存在该key值，会返回旧的value值
            Object temp1 = map.put(s.charAt(i), i);
            Object temp2 = map.put(t.charAt(i)+"", i);
            if(temp1 != temp2) {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {

    }
}
