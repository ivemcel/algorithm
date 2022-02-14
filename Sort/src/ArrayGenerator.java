import java.util.Random;

public class ArrayGenerator {
    
    private ArrayGenerator(){}
    
    public static Integer[] generateOrderedArrayGeneric(int n){
        Integer[] arr = new Integer[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        return arr;
    }

    //生成一个长度为n的随机数组，每个数字的范围是[0, bound]
    public static Integer[] generateRandomArrayGeneric(int n, int bound){
        Integer[] arr = new Integer[n];
        Random rnd = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rnd.nextInt(bound);
        }
        return arr;
    }

    public static int[] generateOrderedArray(int n){
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        return arr;
    }

    public static int[] generateRandomArray(int n, int bound){
        int[] arr = new int[n];
        Random rnd = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rnd.nextInt(bound);
        }
        return arr;
    }
}
