class Solution 
{
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) 
    {
        int carry=0;
        ListNode dummy=new ListNode(0), current=dummy;

        while(l1 !=null || l2 != null || carry != 0) 
        {
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            // Calculate sum and new carry
            int sum = val1 + val2 + carry;
            carry = sum / 10;
            
            // Create the next digit node and advance
            current.next = new ListNode(sum % 10);
            current = current.next;

            // Advance input pointers if they aren't null
            if(l1 != null) l1 = l1.next;
            if(l2 != null) l2 = l2.next;
        }

        return dummy.next;
    }
}
