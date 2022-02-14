public class LeetCode203 {


    public static ListNode removeElements(ListNode head, int val){

        ListNode dummyHead = new ListNode(-1, head);
        ListNode cur = dummyHead;
        while (cur.next != null){
            if(cur.next.val == val){
                cur.next = cur.next.next;
            }else {
                cur = cur.next;
            }
        }

        return dummyHead.next;
    }


    public static void main(String[] args) {
        int[] nums = {1, 2, 6, 3, 4, 5, 6};
        ListNode head = LinkedListTools.createLinkedList(nums);
        ListNode res = LeetCode203.removeElements(head, 6);

    }

}
