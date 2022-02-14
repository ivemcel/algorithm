import java.util.Arrays;

/**
 * @Author ivem
 * @Date Created in 2021/8/7 22:00
 * 对于有序或近乎有序的数组，插入排序的复杂度是O(n),整体插入排序的复杂度是O(n^2);
 * 选择排序复杂度永远是O(n^2);
 */
public class InsertionSortGeneric {

    public static <E extends Comparable<E>> void sortBase(E[] arr){
        for(int i = 0; i < arr.length; i++){
            // 将当前arr[i]插入到合适的位置
//            for(int j = i; j - 1 >= 0; j--){
//                // 如果arr[j]小于arr[j - 1]，将arr[j]插入到arr[j - 1]的左边
//                if(arr[j].compareTo(arr[j - 1]) < 0)
//                    swap(arr, j, j-1);
//                else break;
//            }
            for(int j = i; j - 1 >= 0 && arr[j].compareTo(arr[j-1]) < 0; j--){
                swap(arr, j, j-1);
            }
        }
    }

    public static <E extends Comparable<E>> void sort(E[] arr){
        //arr[0, i)已排好序，arr[i...n)未排序
        //          i                     i                     i                  i
        // 2  4  6  3  1  5 ——> 2  4  6  6  1  5 ——> 2  4  4  6  1  5 ——> 2  3  4  6  1  5
        //          j                  j                   j                 j
        // 6比3大，将6赋值给arr[j]，j--; 4比3大，将4赋值给arr[j],j--；2比3小，将3赋值给arr[j]
        for (int i = 0; i < arr.length; i++) {
            // 将arr[i]插入到合适的位置
            E t = arr[i];  // 先暂存arr[i]这个元素
            // 使用索引j寻找arr[i]实际存放的位置
            int j;
            //j从i开始向左扫描看，如果arr[j-1]大于t,将arr[j-1]赋值给arr[j]
            for(j = i; j - 1 >= 0 && arr[j - 1].compareTo(t) > 0; j--){
                arr[j] = arr[j - 1];
            }
            arr[j] = t;
        }
    }

    public static <E extends Comparable<E>> void sort(E[] arr, int l, int r){
        for (int i = l; i <= r; i++) {
            E t = arr[i];
            int j;
            for(j = i; j - 1 >= l && arr[j - 1].compareTo(t) > 0; j--){
                arr[j] = arr[j - 1];
            }
            arr[j] = t;
        }
    }

    private static <E> void swap(E[] arr, int i, int j){
        E temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] dataSize = {10000, 100000};
        for(int n: dataSize){
            int[] arr = ArrayGenerator.generateRandomArray(n, n);
            int[] arr2 = Arrays.copyOf(arr, arr.length);
            SortingHelper.sortTest("InsertionSort", arr);
            SortingHelper.sortTest("SelectionSort", arr2);

            arr = ArrayGenerator.generateOrderedArray(n);
            arr2 = Arrays.copyOf(arr, arr.length);
            SortingHelper.sortTest("InsertionSort", arr);
            SortingHelper.sortTest("SelectionSort", arr2);
        }
    }
}
