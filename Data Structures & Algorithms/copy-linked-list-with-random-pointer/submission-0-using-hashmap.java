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
        HashMap<Node, Node> map = new HashMap<>();
        Node curr = head;

        //create a copy of each node and store its mapping in HashMap
        while(curr!=null){
            Node newNode = new Node(curr.val);
            map.put(curr, newNode); //put in hashmap, original node and current node
            curr=curr.next;
        }

        //reset curr, so we can start again from original head
        curr = head;

        while(curr!=null){
            Node copy = map.get(curr); //get corresponding copied node

            //recreate connections
            copy.next = map.get(curr.next);
            copy.random = map.get(curr.random);

            curr=curr.next;
        }

        return map.get(head); //return head of copied list
    }
}
