import java.util.ArrayList;
import java.util.List;
import java.util.Random;
        
public class Main {
    public static void main(String[] args) {
        BST<Integer> bst = new BST<>();
//        Random random = new Random();
//        for (int i = 0; i < 10; i++) {
//            bst.add(random.nextInt(10));
//        }
//        System.out.println(bst.isValidBST());

//        ArrayList<Integer> nums = new ArrayList<>();
//        while (!bst.isEmpty()){
//            nums.add(bst.removeMin());
//        }
//        System.out.println(nums);
//        for (int i = 1; i < nums.size(); i++) {
//            if(nums.get(i-1) > nums.get(i))
//                throw new IllegalArgumentException("Error");
//        }
//        System.out.println("success");

//        while (!bst.isEmpty()){
//            nums.add(bst.removeMax());
//        }
//        System.out.println(nums);
//        for (int i = 1; i < nums.size(); i++) {
//            if(nums.get(i-1) < nums.get(i))
//                throw new IllegalArgumentException("Error");
//        }
//        System.out.println("success");

        int[] nums = {5, 3, 6, 8, 4, 2};
        for(int num: nums){
            bst.add(num);
        }
        bst.inOrder();
        System.out.println();
        System.out.println(bst);
        ///////////////
        //     5     //
        //    / \    //
        //   3   6   //
        //  / \   \  //
        // 2  4    8 //
        ///////////////


    }
}
