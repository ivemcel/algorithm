import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public static int[] getLeastNumbers(int[] arr, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        // 将前k个元素放进优先队列中
        for(int i = 0; i < k; i++){
            maxHeap.add(arr[i]);
        }

        // 遍历[k,n]
        for(int i = k; i < arr.length; i++){
            if(!maxHeap.isEmpty() && arr[i] < maxHeap.peek()){
                maxHeap.remove();
                maxHeap.add(arr[i]);
            }
        }
        int[] res = new int[k];
        for(int i = 0; i < k; i++){
            res[i] = maxHeap.remove();
        }
        return res;
    }

    public static int findKthLargest(int[] nums, int k) {
        int len = nums.length;
        // 使用一个含有 k 个元素的最小堆
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int i = 0; i < k; i++) {
            minHeap.add(nums[i]);
        }
        System.out.println("minHeap peek:" + minHeap.peek());
        for (int i = k; i < len; i++) {
            Integer topEle = minHeap.peek();
            // 只要当前遍历的元素比堆顶元素大，堆顶弹出，遍历的元素进去
            if (nums[i] > topEle) {
                minHeap.poll();
                minHeap.offer(nums[i]);
            }
        }
        return minHeap.peek();
    }


    public static void main(String[] args) {
//        int[] arr = {4, 5, 1, 6, 2, 7, 3, 8};
//        int[] res = getLeastNumbers(arr, 3);
//        System.out.println();
//        for (int i = 0; i < res.length; i++) {
//            System.out.print(res[i] + " ");
//        }
        int[] arr = {3, 2, 1, 5, 6, 4};
        int k = 2;
        int res = findKthLargest(arr, 2);
        System.out.println("res: " + res);

    }
}
