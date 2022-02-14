/**
 * @Author: ivem
 * @Date: 2022/2/7 17:57
 * @Description: TODO
 */
public class LeetCode25 {


    private static ListNode reverse(ListNode head){
        ListNode pre = null, cur = head;
        while(cur != null){
            ListNode suc = cur.next;
            cur.next = pre;
            pre = cur;
            cur = suc;
        }
        return pre;
    }

    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();
        for (int i = 1; i <= 5; i++) {
            linkedList.addLast(i);
            System.out.println(linkedList);
        }

    }
}
