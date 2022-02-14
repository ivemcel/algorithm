import java.util.Arrays;

public class ReversePairs {

    private int res = 0;

    public int reversePairs(int[] nums){
        int[] temp = Arrays.copyOf(nums, nums.length);
        res = 0;
        sort(nums, 0, nums.length - 1, temp);
        return res;
    }

    private void sort(int[] arr, int l, int r, int[] temp){
        if(l >= r) return;

        int mid = l + (r - l) / 2; // 解决l+r越界
        sort(arr, l, mid, temp);
        sort(arr, mid + 1, r, temp);
        if(arr[mid] > arr[mid + 1])
            merge(arr, l, mid, r, temp);
    }

    public void merge(int[] arr, int l , int mid, int r, int[] temp){
        // 将arr[l,r]区间的元素复制到到temp[l,r]
        System.arraycopy(arr, l, temp, l,r-l+1);
        int i = l, j = mid + 1;
        // 每轮循环为arr[k]赋值
        for(int k = l;k <= r; k++){
            if(i > mid){
                arr[k] = temp[j];j++;
            }else if(j > r){
                arr[k] = temp[i];i++;
            }else if(temp[i] <= temp[j]){
                arr[k] = temp[i];i++;
            }else {
                res += mid - i +1;
                arr[k] = temp[j];j++;
            }
        }
    }


}
