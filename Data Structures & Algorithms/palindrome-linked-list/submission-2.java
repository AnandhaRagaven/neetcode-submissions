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

        if (head == null || head.next == null) return true;

        // Find Middle
        ListNode slow = head;
        ListNode fast = head;

        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }

        // Reverese second half;

        ListNode prev = null;
        ListNode curr = slow.next;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev =  curr;
            curr = next;

        }

        //check the palindrome
        ListNode left = head;
        ListNode right = prev;

        while(right != null){
            if(left.val != right.val) return false;
            left = left.next;
            right = right.next;

        }

        return true;

    }
}