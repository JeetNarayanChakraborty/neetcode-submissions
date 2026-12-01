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

class Solution 
{
    class nodeAddress
    {
        int val;
        Node address;

        nodeAddress(int val, Node address)
        {
            this.val = val;
            this.address = address;
        }
    }

    private Node dummyNode = new Node(Integer.MAX_VALUE);
    private Map<Integer, Integer> map = new HashMap<>();
    private Map<Integer, nodeAddress> nodeDetails = new HashMap<>();

    public Node copyRandomList(Node head) 
    {
        if(head == null) return null;

        Node p=head, q=dummyNode;

        while(p != null)
        {
            q.next = new Node(p.val);

            if(p.random == null) map.put(p.val, 0);
            else map.put(p.val, p.random.val);

            p = p.next;
            q = q.next;
        }

        p = dummyNode.next;

        while(p != null)
        {
            nodeAddress.put(p.val, p);
            p = p.next;
        }

        p = dummyNode.next;

        while(p != null)
        {
            if(map.containsKey(p.val))
            {
                if(map.get(p.val) == 0)
                {
                    p.random = null;
                }

                else
                {
                    p.random = nodeAddress.get(map.get(p.val));
                }
            }

            p = p.next;
        }

        return dummyNode.next;
    }
}













