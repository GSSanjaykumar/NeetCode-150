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
    public ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));

        for(ListNode node : lists)
        {
            if(node!=null)
            {
                pq.offer(node);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while(!pq.isEmpty())
        {
            ListNode smallest = pq.poll();
            ListNode nextnode = smallest.next;

            tail.next = smallest;
            tail=tail.next;

            if(nextnode!=null)
            {
                pq.offer(nextnode);
            }
        }

        return dummy.next;
        
    }
}