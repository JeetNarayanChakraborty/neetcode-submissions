class Solution 
{
    public int findDuplicate(int[] nums) 
    {
        // Find the intersection point inside the cycle
        int slow=nums[0], fast=nums[0];

        do 
        {
            slow = nums[slow];          // Move 1 step
            fast = nums[nums[fast]];    // Move 2 steps
        } while(slow != fast);

        // Find the entrance to the cycle (the duplicate number)
        slow = nums[0];

        while(slow != fast) 
        {
            slow = nums[slow]; // Move both 1 step at a time
            fast = nums[fast];
        }

        return slow;
    }
}
