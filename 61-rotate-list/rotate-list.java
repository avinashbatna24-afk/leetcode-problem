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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null) return head;
        ListNode temp = head;
        ListNode tail = head;
        int n = 1;
        while(tail.next!=null){
            tail = tail.next;
            n++;
        }
        k = k%n;
        tail.next = head;
        for(int i = 0;i<n-k-1;i++){
            temp = temp.next;
        }
        ListNode nh = temp.next;
        head = nh;
        temp.next = null;
        return head;
    }
}