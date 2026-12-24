/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node temp = head;
        Node node = new Node(0);
        Node tail = node;
        HashMap<Node,Node> map = new HashMap<>();
        while(temp!=null){
            Node curr = new Node(temp.val);
            tail.next = curr;
            tail = tail.next;
            map.put(temp,curr);
            temp = temp.next;
        }
        temp = head;
        tail = node.next;
        while(temp!=null){
            if(temp.random == null) tail.random = null;
            else
                tail.random = map.get(temp.random);
            temp = temp.next;
            tail = tail.next;
        }
        return node.next;
    }
}