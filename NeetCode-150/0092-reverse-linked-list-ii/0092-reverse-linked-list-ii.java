/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode r = dummy;
        
        for(int i = 0;i<right;i++)
        {
            r = r.next;
        }

        ListNode prev = r.next;
        
        ListNode before = dummy;

        for (int i = 1; i < left; i++) {
            before = before.next;
        }

        ListNode current = before.next;

        ListNode end = r.next;

        while(current !=end)
        {
            ListNode noe = current.next;

            current.next = prev;

            prev = current;
            current = noe;
        }

        before.next = prev;

        return dummy.next;
        
    }
}