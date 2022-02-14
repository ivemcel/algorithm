public class SortingHelper {

    private SortingHelper(){}

    public static <E extends Comparable<E>>boolean isSortedGeneric(E[] arr){
        for (int i = 1; i < arr.length; i++) {
            if(arr[i-1].compareTo(arr[i]) > 0)
                return false;
        }
        return true;
    }

    public static <E extends Comparable<E>> void sortTestGeneric(String sortname, E[] arr){
        long startTime = System.nanoTime();
        if(sortname.equals("SelectionSort"))
            SelectionSortGeneric.sort(arr);
        else if(sortname.equals("InsertionSort"))
            InsertionSortGeneric.sort(arr);
        else if(sortname.equals("MergeSort"))
            MergeSortGeneric.sort(arr);
        else if(sortname.equals("MergeSortBU"))
            MergeSortGeneric.sortBU(arr);

        long endTime = System.nanoTime();
        double time = (endTime - startTime) / 1000000000.0;

        if(!SortingHelper.isSortedGeneric(arr))
            throw new RuntimeException(sortname + "failed");
        System.out.println(String.format("%s, n = %d : %ss", sortname, arr.length, time));
    }

    public static boolean isSorted(int[] arr){
        for (int i = 1; i < arr.length; i++) {
            if(arr[i-1] > arr[i])
                return false;
        }
        return true;
    }

    public static <E extends Comparable<E>> void sortTest(String sortname, int[] arr){
        long startTime = System.nanoTime();
        if(sortname.equals("SelectionSort"))
            SelectionSort.sort(arr);
        else if(sortname.equals("InsertionSort"))
            InsertionSort.sort(arr);
        else if(sortname.equals("MergeSort"))
            MergeSort.sort(arr, 0, arr.length-1);
        else if(sortname.equals("MergeSortBU"))
            MergeSort.sortBU(arr);
        else if(sortname.equals("QuickSort"))
            QuickSort.sort(arr,0, arr.length-1);
        else if(sortname.equals("QuickSort2"))
            QuickSort.sort2(arr,0, arr.length-1);
        else if(sortname.equals("QuickSort3"))
            QuickSort.sort3(arr,0, arr.length-1);
        else if(sortname.equals("HeapSort"))
            HeapSort.sort(arr);
        else if(sortname.equals("HeapSort2"))
            HeapSort.sort2(arr);

        long endTime = System.nanoTime();
        double time = (endTime - startTime) / 1000000000.0;

        if(!SortingHelper.isSorted(arr))
            throw new RuntimeException(sortname + "failed");
        System.out.println(String.format("%s, n = %d : %ss", sortname, arr.length, time));
    }

}
