import java.util.Stack;

/**
 * @Author: ivem
 * @Date: 2022/1/29 11:30
 * @Description: TODO
 */
public class Main {
    public static void main(String[] args) {
        TrieMap trieMap = new TrieMap();
        trieMap.put("app", 5);
        trieMap.put("team", 3);
        trieMap.put("that", 6);
        trieMap.put("them", 1);
        trieMap.put("they", 4);
        trieMap.put("zip", 2);
        trieMap.put("zipped", 7);
        System.out.println(trieMap.hasKeyWithPrefix("the"));
        System.out.println(trieMap.containsKey("app"));
        System.out.println(trieMap.shortestPrefixOf("zippeds"));
    }
}
