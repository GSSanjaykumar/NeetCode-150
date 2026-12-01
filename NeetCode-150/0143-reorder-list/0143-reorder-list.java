
class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }

        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode secondhalf = slow.next;
        slow.next=null;

        //reverse 2nd half

        ListNode current = secondhalf;
        ListNode prev = null;

        while(current !=null)
        {
            ListNode next = current.next;
            current.next = prev;
            prev=current;
            current = next;
        }
        secondhalf = prev;
        //Merge

        ListNode first = head;

        while(secondhalf != null)
        {
            ListNode firstnext = first.next;
            ListNode secondhalfnext = secondhalf.next;

            first.next = secondhalf;
            secondhalf.next = firstnext;


            first = firstnext;
            secondhalf = secondhalfnext;
        }

        





    }
}
