/**
 * 6指向5，parent[6]=5
 * 0-→ 1 ←-7      8 ←— 9
 * ↑   ↑          ↑
 * 5   2          3
 * ↑              ↑
 * 6              4
 *
 * parent: 0  1  2  3  4  5  6  7  8  9
 *         1  1  1  8  3  0  5  1  8  8
 */
public class UnionFind2 implements UF{

    private int[] parent;

    public UnionFind2(int size){
        parent = new int[size];
        for (int i = 0; i < size; i++) {
            // 初始化, 每一个parent[i]指向自己, 表示每一个元素自己自成一个集合
            parent[i] = i;
        }
    }

    @Override
    public int getSize(){
        return parent.length;
    }

    // 查找元素p所对应的集合编号，时间复杂度O(h),h为树的高度
    private int find(int p){
        if(p < 0 || p >= parent.length)
            throw new IllegalArgumentException("p is out of bound");
        // 不断去查询自己的父亲节点, 直到到达根节点, 根节点parent[p] == p
        while (p != parent[p])
            p = parent[p];
        return p;
    }

    // 查找元素p和元素q是否属于一个集合，时间复杂度O(h),h为树的高度
    @Override
    public boolean isConnected(int p, int q){
        return find(p) == find(q);
    }

    @Override
    public void unionElements(int p, int q){
        int pRoot = find(p);
        int qRoot = find(q);

        if(pRoot == qRoot)
            return;
        // p所在节点的根节点指向q节点的根节点
        parent[pRoot] = qRoot;
    }

}
