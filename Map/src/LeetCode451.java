import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: ivem
 * @Date: 2021/11/14 11:17
 * @Description: TODO
 */
public class LeetCode451 {

    public static String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (Character c: s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        List<Map.Entry<Character,Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((o1, o2) -> o2.getValue() - o1.getValue());
        StringBuilder res = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : list) {
            System.out.println(entry.getKey() + " " + entry.getValue());
            for(int i = 0; i < entry.getValue(); i++){
                res.append(entry.getKey());
            }
        }
        return res.toString();
    }

    public static String frequencyBucketSort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (Character c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println();
        // 构造一个桶的集合，桶的个数为s的长度 +1，将出现频率为i的字符放到第i个桶里,buckets[0]没有意义
        List<Character>[] buckets = new List[s.length() + 1];
        for(char key : map.keySet()){
            // 某个字符在 HashMap 中的 Value 是几就会被放到第几个桶里
            int value = map.get(key);
            if(buckets[value] == null){
                buckets[value] = new ArrayList<>();
            }
            // 然后将字符放到桶中
            buckets[value].add(key);
        }
        StringBuilder res = new StringBuilder();
        for (int i = buckets.length - 1; i > 0; i--) {
            // 如果桶里有字符
            if (buckets[i] != null) {
                // 遍历桶里的每个字符
                for (char c : buckets[i]) {
                    System.out.println(c + " ");
                    for(int k = i; k > 0; k--){
                        res.append(c);
                    }
                }
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        String str = "tree";
        String s = LeetCode451.frequencyBucketSort(str);
        System.out.println(s);
    }

}
