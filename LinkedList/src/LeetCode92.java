import java.util.List;

public class LeetCode92 {

    public static ListNode reverseBetween(ListNode head, int left, int right) {
        // 1——>2——>3——>4——>5——>null
        //pre  l       r  suc
        ListNode dummyHead = new ListNode(-1);
        dummyHead.next = head;
        ListNode pre = dummyHead;
        for (int i = 0; i < left - 1; i++) {
            pre = pre.next;
        }
        ListNode l = pre.next;
        ListNode r = pre;
        for (int i = 0; i < right - left + 1; i++) {
            r = r.next;
        }
        ListNode suc = r.next;

        pre.next = null;
        r.next = null;
        // 1   2——>3——>4   5——>null
        //pre  l       r  suc
        pre.next = reverseList(l);
        l.next = suc;
        // 1   2<——3<——4   5——>null
        //pre  l       r  suc

        return dummyHead.next;
    }

    // 给头结点反转整个链表
    public static ListNode reverseList(ListNode head) {
        // 不能修改节点的值，只能改变节点的指向。
        // null 1——>2——>3——>null
        // pre cur
        ListNode pre = null;
        ListNode cur = head;
        while (cur != null){
            ListNode next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
        return pre;
    }

    // 反转指定区间,头插法
    public static ListNode reverseBetween2(ListNode head, int left, int right) {
        //  -1——>1——>2——>3——>4——>5
        // dummy     l       r
        //      pre cur
        int len = 0;
        ListNode p = head;
        while (p != null){
            p = p.next;
            len++;
        }
        if(left <= 0 || right > len)
            throw new IllegalArgumentException("left or right is not legal！");

        ListNode dummy = new ListNode(-1, head);
        ListNode pre = dummy, cur = dummy.next;
        for(int i = 0; i < left - 1; i++){
            pre = pre.next;
            cur = cur.next;
        }

        for(int i = 0; i < right - left; i++){
            ListNode suc = cur.next;
            cur.next = suc.next;
            suc.next = pre.next;
            pre.next = suc;
        }

        return dummy.next;
    }



    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        LinkedListTools.printLinkedList(LinkedListTools.createLinkedList(arr));
        ListNode head = LinkedListTools.createLinkedList(arr);
        ListNode res = LeetCode92.reverseBetween2(head, 1, 5);
        LinkedListTools.printLinkedList(res);
    }
}
