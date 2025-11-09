package leetcode;

import java.util.List;

public class Let24 {

    public ListNode swapPairs(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode pre = dummy;

        while (dummy.next != null && dummy.next.next != null) {
            ListNode temp = dummy.next.next.next;

            ListNode next1 = dummy.next;
            ListNode next2 = dummy.next.next;

            dummy.next = next2;
            next2.next = next1;
            next1.next = temp;

            dummy = next1;
        }

        return pre.next;
    }

}
