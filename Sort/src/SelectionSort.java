public class SelectionSort {
    private SelectionSort(){}

    public static void sort(int[] arr){
        // arr[0...i)是有序的；arr[i...n)是无序的；
        for (int i = 0; i < arr.length; i++) {
            // 选择arr[i...n]中的最小值
            for (int j = i; j < arr.length; j++) {
                if(arr[j] < arr[i]){
                    swap(arr, j, i);
                }
            }
        }
    }

    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 2, 1, 4};
        SelectionSort.sort(arr);
        for(int e: arr){
            System.out.print(e + " ");
        }
    }
}
