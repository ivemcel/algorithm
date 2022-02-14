import java.util.Arrays;

public class MergeSortGeneric {

    private MergeSortGeneric(){}

    // 自顶向下的归并排序
    public static <E extends Comparable<E>> void sort1(E[] arr){
        sort1(arr, 0, arr.length - 1);
    }

    private static<E extends Comparable<E>>  void sort1(E[] arr, int l, int r){
        if(l >= r) return;

        int mid = l + (r - l) / 2; // 解决l+r越界
        sort1(arr, l, mid);
        sort1(arr, mid + 1, r);
        if(arr[mid].compareTo(arr[mid + 1]) > 0)
            merge1(arr, l, mid, r);
    }

    /**
     * 索引:    l  l+1     mid l+4         r
     *         ↓           ↓              ↓
     * arr:... 1   3   5   6   2   4   7  8 ...
     *         ↑               ↑
     *         i               j
     * 索引:    0   1   2   3   4   5   6  7
     * temp:   1   3   5   6   2   4   7  8
     */
    // 合并两个有序的区间arr[l, mid]和arr[mid+1, r]
    public static <E extends Comparable<E>> void merge1(E[] arr, int l , int mid, int r){
        // 将数组arr[l,r+1)的元素拷贝到temp数组中
        E[] temp = Arrays.copyOfRange(arr, l, r+1);
        int i = l, j = mid + 1;

        // 每轮循环为arr[k]赋值
        for(int k = l;k <= r; k++){
            // i的范围是[l, mid], j的范围是[mid+1, r]
            if(i > mid){
                // arr[l, mid]的元素已经赋值完成
                // arr[k]=arr[j], arr[j]位置的值可能已经被其他元素覆盖了所以arr[k]=temp[j]
                // 注意，temp和arr索引有一个偏移l
                arr[k] = temp[j - l];j++;
            }else if(j > r){
                // arr[mid+1, r]的元素已经赋值完成
                arr[k] = temp[i - l];i++;
            }else if(temp[i - l].compareTo(temp[j - l]) <= 0){
                arr[k] = temp[i - l];i++;
            }else {
                arr[k] = temp[j - l];j++;
            }
        }
    }

    public static <E extends Comparable<E>> void sort(E[] arr){
        E[] temp = Arrays.copyOf(arr, arr.length);
        sort(arr, 0, arr.length - 1, temp);
    }

    private static<E extends Comparable<E>>  void sort(E[] arr, int l, int r, E[] temp){
        if(l >= r) return;

        int mid = l + (r - l) / 2; // 解决l+r越界
        sort(arr, l, mid, temp);
        sort(arr, mid + 1, r, temp);
        if(arr[mid].compareTo(arr[mid + 1]) > 0)
            merge(arr, l, mid, r, temp);
    }

    public static <E extends Comparable<E>> void merge(E[] arr, int l , int mid, int r, E[] temp){
        // 将arr[l,r]区间的元素复制到到temp[l,r]
        System.arraycopy(arr, l, temp, l,r-l+1);
        int i = l, j = mid + 1;
        // 每轮循环为arr[k]赋值
        for(int k = l;k <= r; k++){
            if(i > mid){
                arr[k] = temp[j];j++;
            }else if(j > r){
                arr[k] = temp[i];i++;
            }else if(temp[i].compareTo(temp[j]) <= 0){
                arr[k] = temp[i];i++;
            }else {
                arr[k] = temp[j];j++;
            }
        }
    }

    /**
     * sz=1,循环遍历arr,对每个sz(有两个元素)归并
     * 索引: 0 1  2 3  4 5  6 7
     * arr: 7 1  4 2  8 3  6 5
     * sz=2，每4个元素归并
     *     [i,i+sz-1][i+sz,i+2sz-1], i+=2sz
     *      ↓  ↓  ↓  ↓
     * 索引: 0  1  2  3 | 4  5  6  7
     * arr: 1  2  7  4 | 3  8  5  6
     * sz=4，每8个元素归并
     *      ↓     ↓        ↓
     * 索引: 0 1 2 3  4 5 6  7 | 8  9
     * arr: 1 2 4 7  3 5 6 8 | 10 9 _ _ _ _ _ _
     */
    // 自底向下的归并排序
    public static <E extends Comparable<E>> void sortBU(E[] arr){
        E[] temp = Arrays.copyOf(arr, arr.length);
        int n = arr.length;
        // 遍历合并的区间长度sz， sz=1、2、4、8、16...
        for(int sz= 1; sz < n; sz += sz){
            // 遍历合并的两个区间的起始位置i
            // 合并[i, i+sz-1]和[i+sz, Math.min(i+sz+sz-1, n-1)]
            for(int i = 0; i + sz < n; i += sz + sz){
                if(arr[i + sz -1].compareTo(arr[i + sz]) > 0){
                    mergeBU(arr, i, i + sz - 1, Math.min(i + sz + sz - 1, n - 1), temp);
                }

            }
        }
    }

    // 合并两个有序的区间 arr[l, mid]和arr[mid+1, r]
    public static <E extends Comparable<E>> void mergeBU(E[] arr, int l , int mid, int r, E[] temp){
        // 将arr[l,r]区间的元素复制到到temp[l,r]
        System.arraycopy(arr, l, temp, l,r-l+1);
        int i = l, j = mid + 1;
        // 每轮循环为arr[k]赋值
        for(int k = l;k <= r; k++){
            if(i > mid){
                arr[k] = temp[j];j++;
            }else if(j > r){
                arr[k] = temp[i]; i++;
            }else if(temp[i].compareTo(temp[j]) <= 0){
                arr[k] = temp[i];i++;
            }else {
                arr[k] = temp[j];j++;
            }
        }
    }

    public static void main(String[] args) {
        int n = 5000000;
        int[] arr = ArrayGenerator.generateRandomArray(n, n);
        int[] arr2 = Arrays.copyOf(arr, arr.length);
        SortingHelper.sortTest("MergeSort", arr);
        SortingHelper.sortTest("MergeSortBU", arr2);

    }

}
