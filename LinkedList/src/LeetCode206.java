public class LeetCode206 {

    public static ListNode reverseList(ListNode head) {
        /**
         *  null————>1————>2————>3————>4————>5————>null
         *   pre    cur
         *
         *  null<————1<————2————>3————>4————>5————>null
         *          pre   cur
         */
        // 链表最后一个节点是null
        ListNode pre = null;
        ListNode cur = head;
        // 当cur=null，结束循环
        while(cur != null){
            ListNode suc = cur.next;
            cur.next = pre;
            pre = cur;
            cur = suc;
        }
        return pre;
    }

    /**
     *  null<———— 1       2 ————> 3 ————> 4
     *           head            tail
     *           pre     cur     suc
     *
     *  null<———— 1 <———— 2       3 ————> 4
     *          head             tail  tail.next
     *                   pre      cur     suc
     *
     *  null<———— 1 <———— 2 <———— 3       4
     *          head             tail  tail.next
     *                           pre      cur
     */
    public static ListNode reverse(ListNode head, ListNode tail) {
        ListNode pre = null;
        ListNode cur = head;
        ListNode suc;
        //ListNode tailNext = tail.next;
        while (cur != tail) {
            suc = cur.next;
            cur.next = pre;
            pre = cur;
            cur = suc;
        }
        head.next = tail;
        //return new ListNode[]{pre, head};
        return pre;
    }

    public static void main(String[] args) {
        int[] list = {1, 2, 3, 4, 5};
        ListNode head = LinkedListTools.createLinkedList(list);
        // LinkedListTools.printLinkedList(head);
        // LinkedListTools.printLinkedList(LeetCode206.reverseList(head));
        ListNode rightNode = head.next.next;
        ListNode res = LeetCode206.reverse(head, rightNode);
        LinkedListTools.printLinkedList(res);

    }

}
