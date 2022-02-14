import java.util.Stack;

public class LinkedListTools {

    public static ListNode createLinkedList(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("array can not be empty");
        }
        ListNode head = new ListNode(arr[0]);
        ListNode curNode = head;
        for (int i = 1; i < arr.length; i++) {
            curNode.next = new ListNode(arr[i]);
            curNode = curNode.next;
        }
        return head;
    }


    public static void printLinkedList(ListNode head) {
        StringBuilder res = new StringBuilder();
        while (head != null) {
            res.append(head.val + "->");
            head = head.next;
        }
        res.append("NULL");
        System.out.println(res.toString());
    }

    public static void reversePrintLinkedList(ListNode head){
        Stack<Integer> stack = new Stack<>();
        while (head != null){
            stack.push(head.val);
            head = head.next;
        }
        int[] res = new int[stack.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = stack.pop();
            if(i == 0)
                System.out.print("NULL<-" + res[i] + "<-");
            else if(i == res.length - 1)
                System.out.print(res[i]);
            else
                System.out.print(res[i] + "<-");
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 6, 3, 4, 5, 6};
        ListNode head = LinkedListTools.createLinkedList(nums);
        LinkedListTools.printLinkedList(head);
        LinkedListTools.reversePrintLinkedList(head);
    }
}
