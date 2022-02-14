/**
 * @Author: ivem
 * @Date: 2022/1/20 11:47
 * @Description: TODO
 */
public class BinarySearchTree {

    private static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(){}
        TreeNode(int val){
            this.val = val;
        }
        TreeNode(int val, TreeNode left, TreeNode right){
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    /* 限定以 root 为根的子树节点必须满足 min < root.val < max */
    public boolean isValidBST(TreeNode root, long min, long max){
        if(root == null) return true;
        if(root.val <= min || root.val >= max) return false;
        // 限定左子树的最大值是 root.val，右子树的最小值是 root.val
        return isValidBST(root.left, min, root.val) && isValidBST(root.right, root.val, max);
    }

    // 返回以node为根的二分搜索树的最小值所在的节点迭代写法
    TreeNode getMin(TreeNode node) {
        // BST 最左边的就是最小的
        while (node.left != null) node = node.left;
        return node;
    }
    // 返回以node为根的二分搜索树的最小值所在的节点递归写法
    private TreeNode getMinNR(TreeNode node){
        if(node.left == null)
            return node;
        return getMinNR(node.left);
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (root.val > key) {
            root.left = deleteNode(root.left, key);
        } else if (root.val < key) {
            root.right = deleteNode(root.right, key);
        }
        else {
            // 处理情况1和2
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            // 处理情况3
            // 获得右子树最小的节点
            TreeNode minNode = getMin(root.right);
            // 删除右子树最小的节点
            root.right = deleteNode(root.right, minNode.val);
            // 用右子树最小的节点替换 root 节点
            root.val = minNode.val;
        }
        return root;
    }

    // 二叉搜索树递归遍历模板
    TreeNode searchBST(TreeNode root, int target){
        if(root == null) return null;
        if(root.val > target) return searchBST(root.left, target);
        if(root.val < target) return searchBST(root.right, target);
        return root;
    }

    TreeNode insertIntoBST(TreeNode root, int val){
        if(root== null) return new TreeNode(val);
        if(root.val < val) return insertIntoBST(root.right, val);
        if(root.val > val) return insertIntoBST(root.left, val);
        return root;
    }



    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

    }


}
