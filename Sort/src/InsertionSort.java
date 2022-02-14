public class InsertionSort {
    public static void sortBase(int[] arr){
        for (int i = 0; i < arr.length; i++) {
//            for (int j = i; j > 0; j--) {
//                if(arr[j-1] > arr[j]){
//                    swap(arr, j-1, j);
//                }else {
//                    break;
//                }
//            }
            for (int j = i; j > 0 && arr [j-1] > arr[j]; j--) {
                swap(arr, j-1, j);
            }
        }
    }

    public static void sort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            // 将arr[i]插入到合适的位置
            int t = arr[i];
            int j;
            //j从i开始向左扫描，如果arr[j-1]大于t,将arr[j-1]赋值给arr[j]
//            for (j = i; j > 0; j--) {
//                if(arr[j - 1] > t){
//                    arr[j] = arr[j - 1];
//                }else {
//                    break; // 必须写上
//                }
//            }
            for(j = i; j > 0 && arr[j - 1] > t; j--){
                arr[j] = arr[j - 1];
            }
            arr[j] = t;
        }
    }

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {6,4,2,3,1,5};
        sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
