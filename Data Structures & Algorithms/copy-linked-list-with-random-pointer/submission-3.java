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
    private Map<Node, Integer> originalListNodeMappings = new HashMap<>();
    private Map<Integer, Integer> originalListNodeDetails = new HashMap<>();
    private Map<Integer, Node> duplicateListNodeMappings = new HashMap<>();

    public Node copyRandomList(Node head) 
    {
        if(head == null) return null;

        int i=1;
        Node p=head, q=dummyNode;

        while(p != null)
        {
            originalListNodeMappings.put(p, i);
            i++;
            p = p.next;
        }

        p = head;
        i = 1;

        while(p != null)
        {
            if(p.random == null) originalListNodeDetails.put(i, 0);
            else originalListNodeDetails.put(i, originalListNodeMappings.get(p.random));

            p = p.next;
            i++;
        }

        p = head;
        i = 1;
        
        while(p != null)
        {
            q.next = new Node(p.val);
            q = q.next;
            p = p.next;

            duplicateListNodeMappings.put(i, q);
            i++;
        }

        q = dummyNode.next;
        i = 1;

        while(q != null)
        {
            if(originalListNodeDetails.containsKey(i))
            {
                int temp = originalListNodeDetails.get(i);
                q.random = duplicateListNodeMappings.get(temp);
            }

            q = q.next;
            i++;
        }

        return dummyNode.next;
    }
}













