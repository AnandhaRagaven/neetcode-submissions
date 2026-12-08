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
    public ListNode deleteNodes(ListNode head, int m, int n) {
        ListNode curr = head;
        while(curr != null){
            for(int i = 1; i < m && curr != null; i++ ){
                curr = curr.next;
            }
            if (curr == null) break;

            ListNode skip = curr.next;
            for (int i = 0; i < n && skip!= null; i++){
                skip = skip.next;
            }

            curr.next= skip;

            curr = skip;
        }

        return head;
    }
}
