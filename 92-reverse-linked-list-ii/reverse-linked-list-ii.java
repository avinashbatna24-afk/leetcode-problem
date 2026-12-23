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
        int count = right - left + 1;
        ListNode before = null;
        ListNode temp = head;
        while(--left>0){
            before = temp;
            temp = temp.next;
        }
        ListNode curr = temp;
        ListNode prev = null;
        while(count-->0){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        if(before!=null) before.next = prev;
        // prev.next = head.next;
        else head = prev;
        temp.next = curr;
        return head;
    }
}