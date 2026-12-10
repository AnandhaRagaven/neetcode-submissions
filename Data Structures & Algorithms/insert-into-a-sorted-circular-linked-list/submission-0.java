/*
// Definition for a Node.
class Node {
    public int val;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _next) {
        val = _val;
        next = _next;
    }
};
*/

class Solution {
    public Node insert(Node head, int insertVal) {
        
        if(head == null){
            Node node = new Node(insertVal);
            node.next = node;
            return node;
        }

        Node curr = head;

        while(true){

            Node next = curr.next;
            

            if(curr.val <= insertVal && next.val >= insertVal) break;

            if(curr.val > next.val){
                if(insertVal >= curr.val || insertVal <= next.val) break;
            }
            


            curr = next;

            if(curr == head) break;


        }

        curr.next = new Node(insertVal, curr.next);

        return head;
    }
}
