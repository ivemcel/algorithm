import java.util.ArrayList;

public class MaxHeap<E extends Comparable<E>> {

    private ArrayList<E> data;

    public MaxHeap(){
        data = new ArrayList<>();
    }

    public void MaxHeap(E[] arr){
        data = new ArrayList<>(arr.length);
        for (int i = parent(arr.length - 1); i >= 0; i--) {
            siftDown(i);
        }
    }

    // 返回堆中的元素个数
    public int size(){
        return data.size();
    }

    // 返回一个布尔值, 表示堆中是否为空
    public boolean isEmpty(){
        return data.isEmpty();
    }

    // 返回完全二叉树的数组表示中，一个索引所表示的元素的父亲节点的索引
    private int parent(int index){
        if(index == 0)
            throw new IllegalArgumentException("index-0 doesn't have parent.");
        return (index - 1) / 2;
    }

    // 返回完全二叉树的数组表示中，一个索引所表示的元素的左孩子节点的索引
    private int leftChild(int index){
        return index * 2 + 1;
    }

    // 返回完全二叉树的数组表示中，一个索引所表示的元素的右孩子节点的索引
    private int rightChild(int index){
        return index * 2 + 2;
    }

    public void swap(int i, int j){
        if(i < 0 || i >= size() || j < 0 || j >= size())
            throw new IllegalArgumentException("Index is illegal.");

        data.set(i, data.get(j));
        data.set(j, data.get(i));
    }

    // 向堆中添加元素
    public void add(E e){
        data.add(e);
        siftUp(data.size() - 1);
    }

    private void siftUp(int k){
        // 索引k > 0且索引k对应节点的值大于索引k对应父节点的值
        while(k > 0 && data.get(k).compareTo(data.get(parent(k))) > 0){
            swap(k, parent(k));
            k = parent(k);
        }
    }

    // 看堆中的最大元素
    public E findMax(){
        if(data.size() == 0)
            throw new IllegalArgumentException("Can not findMax when heap is empty.");
        return data.get(0);
    }

    // 取出堆中最大元素
    public E extractMax(){
        E ret = findMax();
        swap(0, data.size() - 1);
        data.remove(data.size() - 1); // 将数组最后一个元素删除
        siftDown(0);

        return ret;
    }

    private void siftDown(int k){

        while(leftChild(k) < data.size()){
            int j = leftChild(k); // 在此轮循环中,data[k]和data[j]交换位置
            if(j + 1 < data.size() && data.get(j + 1).compareTo(data.get(j)) > 0)
                j = rightChild(k);
            // data[j] 是 leftChild 和 rightChild 中的最大值

            if(data.get(k).compareTo(data.get(j)) >= 0 )
                break;

            swap(k, j);
            k = j;
        }
    }

    // 取出堆中最大的元素，并替换成元素e
    public E replace(E e){
        E ret = findMax();
        data.set(0, e); // 将索引0的元素(堆顶元素)替换为e，此时可能违反了堆的性质
        siftDown(0); // 维护堆的性质
        return ret;
    }

}
