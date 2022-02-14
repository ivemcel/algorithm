import java.util.Arrays;
import java.util.Random;

public class QuickSort {

    public static void sort(int[] arr, int l, int r){
        if(l >= r) return;
        int p = partition(arr, l, r);
        sort(arr, l, p-1);
        sort(arr, p+1, r);
    }

    private static int partition(int[] arr, int l, int r){
        // 生成[l, r]的随机索引
        // int p = l + (new Random()).nextInt(r - l + 1);
        int p = l + (int)(Math.random()*(r-l+1));
        swap(arr, l, p);
        //swap(arr, l, (l + r) / 2); //使用
        // arr[l+1...j] < v, arr[j+1...i-1] >= v
        int j = l;
        for (int i = l + 1; i <= r; i++) {
            if(arr[i] < arr[l]){
                j++;
                swap(arr, j, i);
            }
        }
        swap(arr, l, j);
        return j;
    }

    public static void sort2(int[] arr, int l, int r){
        if(l >= r) return;
        int p = partition2(arr, l, r);
        sort2(arr, l, p-1);
        sort2(arr, p+1, r);
    }

    private static int partition2(int[] arr, int l, int r){
        // 生成[l, r]的随机索引
        //int p = l + (new Random()).nextInt(r - l + 1);
        int p = l + (int)(Math.random()*(r-l+1));
        swap(arr, l, p);
        // arr[l+1...i-1] <= v, arr[j+1...r] >= v
        int i = l + 1, j = r;
        while (true){
            // 在i<=j的条件下，如果arr[i] < arr[l]就继续循环，否则arr[i] >= arr[l]就停止
            while (i <= j && arr[i] < arr[l])
                i++;
            while (j >= i && arr[j] > arr[l])
                j--;
            // i>j已经把数组中的元素遍历完了；i=j表示指向了一个等于标定点的元素，也不需要处理；
            if(i >= j) break;
            swap(arr, i, j);
            i++;
            j--;
        }
        swap(arr, l, j);
        return j;
    }

    public static void sort3(int[] arr, int l, int r){
        if(l >= r) return;
        // 生成[l, r]的随机索引
        // int p = l + (new Random()).nextInt(r - l + 1);
        int p = l + (int)(Math.random() * (r - l + 1));
        swap(arr, l, p);
        // arr[l + 1, lt] < v, arr[lt + 1, i - 1] == v, arr[gt, r] > v
        int lt = l, i = l + 1, gt = r + 1;
        while (i < gt){
            if(arr[i] < arr[l]){
                lt++;
                swap(arr, i, lt);
                i++;
            }else if(arr[i] > arr[l]){
                gt--;
                swap(arr, i, gt);
            }else {
                i++;
            }
        }
        swap(arr, l, lt);
        // arr[l, lt - 1] < v, arr[lt, gt - 1] == v, arr[gt, r] > v
        sort3(arr, l, lt - 1);
        sort3(arr, gt, r);
    }

    private static void swap(int[] arr, int i, int j){
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    public static void main(String[] args) {
//        int[] arr = {6,4,2,3,1,5};
//        sort(arr,0, arr.length - 1);
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
        int n = 100000;
        int[] arr1 = ArrayGenerator.generateRandomArray(n, n);
        int[] arr2 = Arrays.copyOf(arr1, arr1.length);
        int[] arr3 = Arrays.copyOf(arr1, arr1.length);
        SortingHelper.sortTest("QuickSort", arr1);
        SortingHelper.sortTest("QuickSort2", arr2);
        SortingHelper.sortTest("QuickSort3", arr3);

        arr1 = ArrayGenerator.generateOrderedArray(n);
        arr2 = Arrays.copyOf(arr1, arr1.length);
        arr3 = Arrays.copyOf(arr1, arr1.length);
        SortingHelper.sortTest("QuickSort", arr1);
        SortingHelper.sortTest("QuickSort2", arr2);
        SortingHelper.sortTest("QuickSort3", arr3);

        arr1 = ArrayGenerator.generateRandomArray(n, 1);
        arr2 = Arrays.copyOf(arr1, arr1.length);
        arr3 = Arrays.copyOf(arr1, arr1.length);
        SortingHelper.sortTest("QuickSort", arr1);
        SortingHelper.sortTest("QuickSort2", arr2);
        SortingHelper.sortTest("QuickSort3", arr3);

    }
}
