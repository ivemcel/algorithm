import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class LeetCode23 {

    public static ListNode mergeKLists1(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((o1, o2) -> o1.val - o2.val);
        for (ListNode head:lists) {
            while(head != null){
                pq.add(head);
                System.out.print(head.val + " ");
                head = head.next;
            }
        }
        System.out.println();

        ListNode dummyHead = new ListNode(-1);
        ListNode cur = dummyHead;
        while(!pq.isEmpty()){
            cur.next = pq.poll();
            cur = cur.next;
        }
        return dummyHead.next;
    }

    public static ListNode mergeKLists(ListNode[] lists) {

        if (lists.length == 0) return null;

        ListNode dummyHead = new ListNode(0);
        ListNode cur = dummyHead;
        PriorityQueue<ListNode> pq = new PriorityQueue<>((o1, o2) -> o1.val - o2.val);

        for (ListNode list : lists) {
            if (list != null) pq.add(list);
        }

        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            cur.next = node;
            cur = cur.next;
            if (node.next != null) {
                pq.add(node.next);
            }
        }
        return dummyHead.next;
    }

    public static void main(String[] args) {

        int[] nums1 = {1, 4, 5};
        int[] nums2 = {1, 3, 4};
        int[] nums3 = {2, 6};

        ListNode head1 = LinkedListTools.createLinkedList(nums1);
        LinkedListTools.printLinkedList(head1);

        ListNode head2 = LinkedListTools.createLinkedList(nums2);
        LinkedListTools.printLinkedList(head2);

        ListNode head3 = LinkedListTools.createLinkedList(nums3);
        LinkedListTools.printLinkedList(head3);

        ListNode[] lists = {head1, head2, head3};
        ListNode head = mergeKLists(lists);
        LinkedListTools.printLinkedList(head);

    }

}
