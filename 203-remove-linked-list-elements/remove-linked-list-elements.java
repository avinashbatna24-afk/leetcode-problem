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
    public ListNode removeElements(ListNode head, int val) {
        if(head == null) return null;
        if(head.next == null){
            if(head.val == val) return null;
            else return head;
        }
        ListNode node = new ListNode(0);
        node.next = head;
        ListNode temp = node;
        while(temp.next!=null){
            if(temp.next.val == val){
                    temp.next = temp.next.next;
            }
            else temp = temp.next;
        }
        return node.next;
    }
}