class Solution 
{
    public double findMedianSortedArrays(int[] nums1, int[] nums2) 
    {
        // Swap arrays if nums1 is larger
        if(nums1.length > nums2.length) 
        {
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        int low=0, m=nums1.length, n=nums2.length, high=m;

        while(low <= high) 
        {
            int cut1 = low + (high - low) / 2;
            int cut2 = (m + n + 1) / 2 - cut1;

            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];

            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];

            // Valid partition found
            if(left1 <= right2 && left2 <= right1) 
            {
                int maxLeft = Math.max(left1, left2);
                
                // Odd total length
                if((m + n) % 2 == 1) 
                {
                    return maxLeft;
                }
                
                // Even total length
                int minRight = Math.min(right1, right2);
                return (maxLeft + minRight) / 2.0;
            }

            // Adjust binary search boundaries
            if(left1 > right2) high = cut1 - 1;
            else low = cut1 + 1;
        }

        return 0.0;
    }
}
