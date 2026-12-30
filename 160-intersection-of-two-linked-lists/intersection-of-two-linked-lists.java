/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode heada, ListNode headb) {
        if(heada == null || headb == null) return null;
        ListNode pa = heada;
        ListNode pb = headb;
        while(pa!=pb){
            pa = (pa == null) ? headb : pa.next;
            pb = (pb == null) ? heada : pb.next;
        }
        return pa;

    }
}