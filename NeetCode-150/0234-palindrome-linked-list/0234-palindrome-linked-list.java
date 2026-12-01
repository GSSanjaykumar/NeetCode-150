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
    public boolean isPalindrome(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = head;

        while(fast!=null && fast.next!=null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }



        ListNode current = slow.next;
        ListNode prev = null;

        while(current!=null)
        {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        ListNode left = head;
        ListNode right = prev;


        while(right != null)
        {
            if(left.val != right.val)
            {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
        
    }
}