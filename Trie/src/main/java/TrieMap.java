/**
 * @Author: ivem
 * @Date: 2022/1/29 11:22
 * @Description:  底层用Trie树实现的键值映射，键为String类型，值为类型 V
 */

class TrieMap<V> {
    private static final int R = 256;

    private class TrieNode<V>{
        V val = null;
        TrieNode<V>[] children = new TrieNode[R];
    }
    // Trie 树的根节点
    private TrieNode<V> root;
    // 记录Trie树中键值对的个数
    private int size;

    public TrieMap(){
        root = new TrieNode<>();
        size = 0;
    }

    // 在字典树查找key对应的节点
    // 若节点不为空说明存在前缀为key的键
    // 若节点不为空且节点值不为空，说明key存在
    public TrieNode<V> getNode(String key){
        // 从根节点root开始搜索 key
        TrieNode<V> p = root;
        for(int i = 0; i < key.length(); i++){
            if(p == null) return null;
            // p节点不为空，继续向下搜索
            char c = key.charAt(i);
            p = p.children[c];
        }
        return p;
    }

    // 判断是否存在前缀为key的键
    public boolean hasKeyWithPrefix(String prefix){
        // 只要key对应的节点存在就说明存在前缀为key的键
        return getNode(prefix) != null;
    }

    // 在字典树查找是否存在key，若存在返回key对应的值，否则返回null
    public V get(String key){
        TrieNode<V> node = getNode(key);
        if(node != null && node.val != null){
            return node.val;
        }
        return null;
    }

    // 在字典树查找是否存在key
    public boolean containsKey(String key){
        return get(key) != null;
    }

    // 在字典树中添加或修改键值对
    public void put(String key, V val){
        if(!containsKey(key)) size++;
        TrieNode<V> node = root;
        for(int i = 0; i < key.length(); i++){
            char c = key.charAt(i);
            if(node.children[c] == null){
                node.children[c] = new TrieNode<>();
            }
            node = node.children[c];
        }
        node.val = val;
    }

    // 在trie所有键中查找query的最短前缀，查找的query长度一般大于trie中的键
    public String shortestPrefixOf(String query){
        TrieNode<V> p = root;
        for(int i = 0; i < query.length(); i++){
            // 向下搜索结束条件
            if(p == null) {
                return "";
            }
            // 找到一个键是 query 的前缀
            if(p.val != null) {
                return query.substring(0, i);
            }
            char c = query.charAt(i);
            p = p.children[c];
        }
        // 如果query本身就是一个键，遍历query结束后，p指向一个TrieNode，该节点children全null，val值不为空
        if (p != null && p.val != null) {
            // 如果 query 本身就是一个键
            return query;
        }
        return "";
    }
    // 在 Map 中删除 key
    public void remove(String key) {
        if (!containsKey(key)) {
            return;
        }
        // 递归修改数据结构要接收函数的返回值
        root = remove(root, key, 0);
        size--;
    }

    // 定义：在以 node 为根的 Trie 树中删除 key[i..]，返回删除后的根节点
    private TrieNode<V> remove(TrieNode<V> node, String key, int i) {
        if (node == null) {
            return null;
        }
        if (i == key.length()) {
            // 找到了 key 对应的 TrieNode，删除 val
            node.val = null;
        } else {
            char c = key.charAt(i);
            // 递归去子树进行删除
            node.children[c] = remove(node.children[c], key, i + 1);
        }
        // 后序位置，递归路径上的节点可能需要被清理
        if (node.val != null) {
            // 如果该 TireNode 存储着 val，不需要被清理
            return node;
        }
        // 检查该 TrieNode 是否还有后缀
        for (int c = 0; c < R; c++) {
            if (node.children[c] != null) {
                // 只要存在一个子节点（后缀树枝），就不需要被清理
                return node;
            }
        }
        // 既没有存储 val，也没有后缀树枝，则该节点需要被清理
        return null;
    }
}
