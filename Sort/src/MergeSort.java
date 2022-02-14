import java.util.Arrays;

public class MergeSort {

    public static void sort(int[] arr, int l ,int r){
        if(l >= r) return;
        int mid = (l + r) / 2;
        sort(arr, l ,mid);
        sort(arr, mid + 1, r);
        merge2(arr, l, mid, r);
    }

    public static void sortBU(int[] arr){
        int n = arr.length;
        // 遍历合并的区间长度
        for (int sz = 1; sz < n; sz+=sz) {
            // 遍历合并的两个区间的起始位置
            for (int i = 0; i + sz < n; i += sz + sz) {
                if(arr[i + sz -1] > arr[i + sz])
                    merge2(arr, i, i + sz - 1, Math.min(i + sz + sz - 1, n - 1));
            }
        }
    }

    private static void merge(int[] arr, int l , int mid, int r){
        // 将数组arr[l,r+1)的元素拷贝到temp数组中
        int[] temp = Arrays.copyOfRange(arr, l, r + 1);
        int i = l, j = mid + 1;
        for (int k = l; k <= r; k++) {
            // arr[i]和arr[j]
            if(i > mid){
                // temp数组索引是从0开始的
                arr[k] = temp[j - l];j++;
            }else if(j > r){
                arr[k] = temp[i - l]; i++;
            }else if(temp[i - l] <= temp[j - l]){
                arr[k] = temp[i - l]; i++;
            }else {
                arr[k] = temp[j - l]; j++;
            }
        }
    }

    public static void merge2(int[] arr, int l, int mid, int r){
        int[] temp = new int[r - l + 1];
        int i = l, j = mid + 1;
        int index = 0;
        // 两指针都不越界
        while(i <= mid && j <= r){
            temp[index++] = arr[i] < arr[j] ? arr[i++] : arr[j++];
        }
        // 有一个指针越界
        while(i <= mid){
            temp[index++] = arr[i++];
        }
        while(j <= r){
            temp[index++] = arr[j++];
        }
        for(int k = 0; k < temp.length; k++){
            arr[l + k] = temp[k];
        }
    }

    public static void main(String[] args) {
        int[] arr = {6,4,2,3,1,5};
        sort(arr,0, arr.length - 1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        int n = 5000000;
        int[] arr1 = ArrayGenerator.generateRandomArray(n, n);
        int[] arr2 = Arrays.copyOf(arr1, arr1.length);
        SortingHelper.sortTest("MergeSort", arr1);
        SortingHelper.sortTest("MergeSortBU", arr2);

    }

}
