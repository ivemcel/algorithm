import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Main {

    public static Object getKey(Map map, Object value){
        List<Object> keyList = new ArrayList<>();
        for(Object key: map.keySet()){
            if(map.get(key).equals(value)){
                keyList.add(key);
            }
        }
        return keyList;
    }

    static int hash(Object key) {
        int h;
        return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }

    public static void main(String[] args) {
        int[] arr = {8, 9, 4, 6, 5};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(i, arr[i]);
        }
        Arrays.sort(arr);
        for(int e : arr){
            System.out.println(e + " " + getKey(map, e)); //输出排序后元素
        }

        HashMap<String, Integer> map2 = new HashMap<>(12);
        System.out.println(map2);
        ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();

    }


}
