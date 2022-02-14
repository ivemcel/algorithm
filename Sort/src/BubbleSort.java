
public class BubbleSort {
    public static void sort(int[] arr){
        for(int i = 0; i < arr.length - 1; i++){
            // 将数字大的冒泡到右边
            for(int j = 0; j < arr.length - 1; j++){
                if(arr[j] > arr[j+1]){
                    swap(arr, j, j+1);
                }
            }
        }
    }

    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void printArray(int[] arr){
        for (int num:arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // int[] arr = new int[]{5, 3, 7, 1};
        int[] arr = {5, 3, 7, 1};
        sort(arr);
        printArray(arr);
    }
}
