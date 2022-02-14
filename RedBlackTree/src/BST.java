import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BST<E extends Comparable<E>> {
    private class Node{

        public E e;
        public Node left, right;

        public Node(E e){
            this.e = e;
            left = null;
            right = null;
        }

        public Node(E e, Node left, Node right){
            this.e = e;
            this.left = left;
            this.right = right;
        }
    }

    private Node root;
    private int size;

    public BST(){
        root = null;
        size = 0;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    // 向二分搜索树添加新的元素e
    public void add(E e){
        root = add(root, e);
    }

    // 向以node为根的二分搜索树中插入元素E,递归算法
    // 返回插入新节点后二分搜索树的根
    public Node add(Node node, E e){
        if(node == null){
            size++;
            return new Node(e);
        }

        if(e.compareTo(node.e) < 0)
            node.left = add(node.left, e);
        else if(e.compareTo(node.e) > 0){
            node.right = add(node.right, e);
        }
        return node;
    }

    // 看二分搜索树中是否包含元素e
    public boolean contains(Node node, E e){
        if(node == null)
            return false;
        if(e.compareTo(node.e) == 0){
            return true;
        }else if(e.compareTo(node.e) < 0)
            return contains(node.left, e);
        else // e.compareTo(node.e) > 0
            return contains(node.right, e);
    }

    public void preOrder(){
        preOrder(root);
    }

    private void preOrder(Node node){
        if(node == null)
            return;
        System.out.print(node.e + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    public void inOrder(){
        inOrder(root);
    }

    private void inOrder(Node node){
        if(node == null)
            return;

        inOrder(node.left);
        System.out.print(node.e + " ");
        inOrder(node.right);
    }

    private Integer pre = Integer.MIN_VALUE; // 记录上一个节点的值，初始值为Long的最小值

    public boolean isValidBST(){
        return isValidBST(root);
    }
    private boolean isValidBST(Node node){
        if(node == null) return true;
        boolean l = isValidBST(node.left);
        if((Integer)node.e <= pre) return false;
        pre = (Integer)node.e;
        boolean r = isValidBST(node.right);
        return l && r;
    }

    public void postOrder(){
        postOrder(root);
    }

    private void postOrder(Node node){
        if(node == null)
            return;

        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.e + " ");
    }

    /**
     * 0.先把根节点放入队列
     * 1.每一次弹出节点就打印
     * 2.先把左节点放入队列再把右节点放入队列
     */
    public void levelOrder(){
        Queue<Node> queue = new LinkedList<>();
        // 先放头结点
        queue.add(root);
        while (!queue.isEmpty()) {
            // 每一次弹出节点就打印
            Node cur = queue.remove();
            System.out.println(cur.e);
            if (cur.left != null)
                queue.add(cur.left);
            if (cur.right != null)
                queue.add(cur.right);
        }
    }

    // 寻找二分搜索树中的最小元素
    public E minimum(){
        if(size == 0)
            throw new IllegalArgumentException("BST is empty");
        return minimum(root).e;
    }
    // 返回以node为根的二分搜索树的最小值所在的节点
    private Node minimum(Node node){
        if(node.left == null)
            return node;
        return minimum(node.left);
    }

    // 寻找二分搜索树中的最大元素
    public E maximum(){
        if(size == 0)
            throw new IllegalArgumentException("BST is empty");
        return maximum(root).e;
    }
    private Node maximum(Node node){
        if(node.right == null)
            return node;
        return maximum(node.right);
    }

    /**
     * 0.先把根节点压入栈
     * 1.每次从栈中弹出一个节点
     * 2.打印（处理）这个节点
     * 3.先压右再压左
     */
    public void preOrderNR() {
        Stack<Node> stack = new Stack<Node>();
        // 先把根结点压入栈
        stack.push(root);
        // 只要栈不空，周而复始
        while (!stack.isEmpty()) {
            // 从栈中弹出一个节点
            Node cur = stack.pop();
            // 打印这个节点
            System.out.print(cur.e + " ");
            // 右节点不为空，先把右节点压入栈
            if (cur.right != null) {
                stack.push(cur.right);
            }
            // 左节点不为空，后把左节点压入栈
            if (cur.left != null) {
                stack.push(cur.left);
            }
        }
    }

    // 从二分搜索树中删除最小值所在节点, 返回最小值
    public E removeMin(){
        E ret = minimum();
        root = removeMin(root);
        return ret;
    }
    // 删除以node为根的二分搜索树中的最小节点，返回删除节点后的新的二分搜索树的根
    private Node removeMin(Node node){
        if(node.left == null){
            Node rightNode = node.right;
            node.right = null;
            size--;
            return rightNode;
        }
        node.left = removeMin(node.left);
        return node;
    }

    public E removeMax(){
        E ret = maximum();
        root = removeMax(root);
        return ret;
    }
    private Node removeMax(Node node){
        if(node.right == null){
            Node leftNode = node.left;
            node.left = null;
            size--;
            return leftNode;
        }
        node.right = removeMax(node.right);
        return node;
    }

    public void remove(E e){
        root = remove(root, e);
    }

    private Node remove(Node node, E e){
        if(node == null)return null;
        if(e.compareTo(node.e) < 0){
            node.left = remove(node.left, e);
            return node;
        }
        else if(e.compareTo(node.e) > 0){
            node.right = remove(node.right, e);
            return node;
        }
        else {
            if(node.left == null){
                Node rightNode = node.right;
                node.right = null;
                size--;
                return rightNode;
            }
            if(node.right == null){
                Node leftNode = node.left;
                node.left = null;
                size--;
                return leftNode;
            }
            // 找到比待删除节点大的最小节点，即待删除节点右子树的最小节点
            // 用这个节点代替待删除节点的位置
            Node successor = minimum(node.right);
            successor.right = removeMin(node.right);
            successor.left = node.left;
            node.left = node.right = null;
            return successor;
        }
    }

    /**
     * 1.每颗子树的左边界进栈
     * 2.依次弹出过程中 先打印节点，后对弹出节点的右树重复步骤1
     */
    public void inOrderNR(){
        Stack<Node> stack = new Stack<Node>();
        while (!stack.isEmpty() || root != null) {
            // 每棵子树整棵树的左边界进栈（来到一个节点，把这个节点的左边界都压入栈）
            if (root != null) {
                stack.push(root);
                root = root.left;
            } else {
                // 依次弹出节点
                root = stack.pop();
                // 打印节点
                System.out.print(root.e + " ");
                // 对弹出节点的右树继续压左边界
                root = root.right;
            }
        }
    }

    /**
     * 0.先把根节点压入输入栈
     * 1.每次从输入栈弹出节点
     * 2.cur放入输出栈
     * 3.先把左节点压入输入栈再把右节点压入输入栈
     */
    public void postOrderNR(){
        Stack<Node> s1 = new Stack<>();
        Stack<Node> s2 = new Stack<>();
        s1.push(root);
        while (!s1.isEmpty()){
            Node cur = s1.pop();
            s2.push(cur);
            if(cur.left != null)
                s1.push(cur.left);
            if(cur.right != null)
                s1.push(cur.right);
        }
        while (!s2.isEmpty())
            System.out.print(s2.pop().e + " ");
    }

    @Override
    public String toString(){
        StringBuilder res = new StringBuilder();
        generateBSTString(root, 0, res);
        return res.toString();
    }

    private void generateBSTString(Node node, int depth, StringBuilder res){
        if(node == null){
            res.append(generateDepthString(depth) + "null\n");
            return;
        }
        res.append(generateDepthString(depth) + node.e + "\n");
        generateBSTString(node.left,depth + 1, res);
        generateBSTString(node.right,depth + 1, res);
    }

    private String generateDepthString(int depth){
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            res.append("--");
        }
        return res.toString();
    }

}
