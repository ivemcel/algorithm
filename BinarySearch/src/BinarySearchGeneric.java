public class BinarySearchGeneric {

    private BinarySearchGeneric(){}

    // 非递归实现二分查找法
    public static <E extends Comparable<E>> int search(E[] data, E target){
        int l = 0, r = data.length - 1;
        // 在data[l, r]的范围中查找target
        while (l <= r){
            int mid = l + (r - l) / 2;
            if(data[mid].compareTo(target) == 0)
                return mid;
            if(data[mid].compareTo(target) < 0)
                l = mid + 1;
            else
                r = mid - 1;
        }
        return -1;
    }

    // 递归实现二分查找法
    public static <E extends Comparable<E>> int searchR(E[] data, E target){
        return searchR(data,0,data.length - 1, target);
    }

    private static <E extends Comparable<E>> int searchR(E[] data, int l, int r, E target){
        if(l > r) return -1;

        // int mid = (l + r) / 2;
        int mid = l + (l - r) / 2; 
        if(data[mid].compareTo(target) == 0)
            return mid;

        // 要找的target在右边
        if(data[mid].compareTo(target) < 0)
            return searchR(data, mid + 1, r, target);
        else
            return searchR(data, l,mid - 1, target);
    }

    // 在data中寻找大于target的最小值索引
    public static <E extends Comparable<E>> int upper(E[] data, E target){
        int l = 0, r = data.length;
        // 在data[l, r]的范围中寻找解
        while (l < r){
            int mid = l + (r - l) / 2;
            if(data[mid].compareTo(target) <= 0){
                l = mid + 1;
            }else {
                r = mid;
            }
        }
        return l;
    }

    // >target, 返回最小值索引； ==target，返回最大索引
    public static <E extends Comparable<E>> int upperCeil(E[] data, E target){
        int u = upper(data, target);
        if(u - 1 >= 0 && data[u-1].compareTo(target) == 0)
            return u-1;
        return u;
    }

    public static void main(String[] args) {
        Integer[] arr = {1, 1, 3, 3, 5, 5};
        for (int i = 0; i <= 6; i++) {
            System.out.print(BinarySearchGeneric.upperCeil(arr, i) + " ");
        }
    }
}
