public class SelectionSortGeneric {
    private SelectionSortGeneric(){}

    public static <E extends Comparable<E>> void sort(E[] arr){
        // arr[0...i)是有序的；arr[i...n)是无序的；
        for (int i = 0; i < arr.length; i++) {
            // 选择arr[i...n]中最小值的索引
            int minIndex = i;
            for (int j = i; j < arr.length; j++) {
                if(arr[j].compareTo(arr[minIndex]) < 0)
                    minIndex = j;
            }
            swap(arr, i, minIndex);
        }
    }

    private static <E> void swap(E[] arr, int i, int j){
        E temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        /*
        Integer[] arr = {5, 3, 2, 9, 4};
        SelectionSortGeneric.sort(arr);
        for(int e: arr){
            System.out.println(e);
        }

        Student[] students = {
                new Student("Alice", 78),
                new Student("Tom", 89),
                new Student("Charles", 95)
        };
        SelectionSortGeneric.sort(students);
        for(Student student: students){
            System.out.println(student);
        }*/
        // 一个int值占4个字节byte，一个字节是8位bit
        int[] dataSize = {10000, 100000};
        for(int n: dataSize){
            int[] arr = ArrayGenerator.generateRandomArray(n, n);
            SortingHelper.sortTest("SelectionSort", arr);
        }
    }
}
