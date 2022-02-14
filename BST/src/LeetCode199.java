import javax.swing.tree.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: ivem
 * @Date: 2021/11/27 18:22
 * @Description: TODO
 */
public class LeetCode199 {

     public class TreeNode {
         int val;
         TreeNode left;
         TreeNode right;
         TreeNode(){};
         TreeNode(int val){
            this.val = val;
         }
         TreeNode(int val, TreeNode left, TreeNode right){
             this.val = val;
             this.left = left;
             this.right = right;
         }
     }
    List<Integer> res = new ArrayList<>();

    public List<Integer> rightSideView(TreeNode root) {
        dfs(root, 0);
        return res;
    }

    private void dfs(TreeNode root, int depth){
        if(root == null) return;
        if(depth == res.size()){
            res.add(root.val);
        }
        depth++;
        dfs(root.right, depth);
        dfs(root.left, depth);
    }

    public static void main(String[] args) {

    }
}
