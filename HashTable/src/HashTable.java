import java.util.TreeMap;

public class HashTable<K, V> {

    private TreeMap<K, V>[] hashtable; // TreeMap数组
    private int size; // 存储的元素个数
    private int M; // 合适的素数M

    // 构造函数
    public HashTable(int M){
        this.M = M;
        size = 0;
        hashtable = new TreeMap[M];  // M个TreeMap
        for(int i = 0 ; i < M ; i ++)
            hashtable[i] = new TreeMap<>();
    }

    public HashTable(){
        this(97);
    }

    // 哈希函数
    private int hash(K key){
        return (key.hashCode() & 0x7fffffff) % M;
    }

    public int getSize(){
        return size;
    }

    public void add(K key, V value){
        //hash(key)表示将key映射为hashtable中的一个索引
        TreeMap<K, V> map = hashtable[hash(key)];
        if(map.containsKey(key))
            // 修改当前key的value
            map.put(key, value);
        else{
            // 添加数据
            map.put(key, value);
            size ++;
        }
    }

    public V remove(K key){
        V ret = null;
        TreeMap<K, V> map = hashtable[hash(key)];
        if(map.containsKey(key)){
            ret = map.remove(key);
            size --;
        }
        return ret;
    }

    public void set(K key, V value){
        TreeMap<K, V> map = hashtable[hash(key)];
        if(!map.containsKey(key))
            throw new IllegalArgumentException(key + " doesn't exist!");

        map.put(key, value);
    }

    public boolean contains(K key){
        return hashtable[hash(key)].containsKey(key);
    }

    public V get(K key){
        return hashtable[hash(key)].get(key);
    }
}
