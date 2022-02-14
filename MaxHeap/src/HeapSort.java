public class HeapSort {
    public static void sort(int[] data){
        MaxHeap maxHeap = new MaxHeap();
        for (int e: data) {
            maxHeap.add(e);
        }
        for (int i = data.length - 1; i >= 0; i--) {
            data[i] = (int) maxHeap.extractMax();
        }
    }

    public static void sort2(int[] data){
        if(data.length <= 1) return;
        // heapify操作：从最后一个非叶子节点开始，对每一个节点siftDown操作
        for (int i = (data.length - 2) / 2; i >= 0; i--) {
            siftDown(data, i, data.length);
        }

        for (int i = data.length - 1; i >= 0; i--) {
            swap(data,0, i); // 将堆顶元素放到最后一个位置，i--，次大的元素放到倒数第二个位置...
            siftDown(data, 0, i);
        }
    }

    // 对data[0, n)形成的最大堆中索引k的元素执行siftDown操作
    private static void siftDown(int[] data, int k, int n){
        while(2 * k + 1 < n){
            int j = 2 * k + 1; // 在此轮循环中,data[k]和data[j]交换位置
            if(j + 1 < n && data[j + 1] > data[j])
                j++;  // data[j] 是 leftChild 和 rightChild 中的最大值
            if(data[k] >= data[j])
                break;
            swap(data, k, j);
            k = j;
        }
    }

    private static void swap(int[] arr, int i, int j){
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

}
