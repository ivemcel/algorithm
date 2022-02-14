/**
 * @Author ivem
 * @Date Created in 2021/8/10 20:17
 * @Description 链表数据结构
 * addLast(e) O(n)      removeLast(e) O(n)
 * addFirst(e) O(1)     removeFirst(e) O(1)
 * add(index,e) O(n)   remove(index,e) O(n)
 * set(index,e) O(n), get(index) O(n), contains(e) O(n)
 * 只对链表头增、删、查进行操作 O(1)
 */
public class LinkedList<E> {
    private class Node{
        public E e;
        public Node next;

        public Node(E e, Node next){
            this.e = e;
            this.next = next;
        }

        public Node(E e){
            this(e, null);
        }

        public Node(){
            this(null, null);
        }

        @Override
        public String toString(){
            return e.toString();
        }
    }

    private Node dummyHead;
    private int size;

    public LinkedList(){
        dummyHead = new Node(null, null);
        size = 0;
    }

    // 获取链表中的元素个数
    public int getSize(){
        return size;
    }

    // 返回链表是否为空
    public boolean isEmpty(){
        return size == 0;
    }

    // 在链表的index(0-based)位置添加新的元素e
    public void add(int index, E e){
        if(index < 0 || index > size)
            throw new IllegalArgumentException("Add failed. Illegal index");

        Node prev = dummyHead;
        // 找index前面那一个节点prev
        for (int i = 0; i < index; i++) {
            prev = prev.next;
        }
        // 找到了待插入节点node的前一个节点prev
//            Node node = new Node(e);
//            node.next = prev.next;
//            prev.next = node;
        // 创建了一个Node节点，节点属性e存储是实际数据，节点next属性存储前一个节点prev
        // prev节点的next属性
        prev.next = new Node(e, prev.next);
        size++;
    }

    // 在链表头添加新的元素e
    public void addFirst(E e){
        add(0, e);
    }

    public void addLast(E e){
        add(size, e);
    }

    // 获取链表第index位置处的元素，在链表中不是一个常用的操作，练习用
    public E get(int index){
        if(index < 0 || index >= size)
            throw new IllegalArgumentException("Get failed. Illegal index");
        Node cur = dummyHead.next;
        // 找第index位置处的节点
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur.e;
    }

    public E getFirst(){
        return get(0);
    }

    public E getLast(){
        return get(size - 1);
    }

    // 修改链表第index位置处的元素，在链表中不是一个常用的操作，练习用
    public void set(int index, E e){
        if(index < 0 || index >= size)
            throw new IllegalArgumentException("Set failed. Illegal index");
        Node cur = dummyHead.next;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        cur.e = e;
    }

    // 查找链表中是否含有元素e
    public boolean contains(E e){
        Node cur = dummyHead.next;
        while (cur != null){
            if(cur.e == e)
                return true;
            cur = cur.next;
        }
        return false;
    }

    // 从链表中删除index位置处的元素，返回删除的元素，练习用
    public E remove(int index){
        if(index < 0 || index >= size)
            throw new IllegalArgumentException("Remove failed. Illegal index");
        Node prev = dummyHead;
        // 找到待删除元素前一个位置的节点prev
        for (int i = 0; i < index; i++) {
            prev = prev.next;
        }
        Node retNode = prev.next;
        prev.next = retNode.next;
        retNode.next = null;
        size--;

        return retNode.e;
    }

    public E removeFirst(){
        return remove(0);
    }

    public E removeLast(){
        return remove(size - 1);
    }

    @Override
    public String toString(){
        StringBuilder res = new StringBuilder();
//        Node cur = dummyHead.next;
//        while (cur != null){
//            res.append(cur + "—>");
//            cur = cur.next;
//        }
        for(Node cur = dummyHead.next; cur != null; cur = cur.next)
            res.append(cur + "—>");
        res.append("NULL");
        return res.toString();
    }


}


