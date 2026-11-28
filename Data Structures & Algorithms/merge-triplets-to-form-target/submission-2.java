class Solution 
{
    private boolean isValid(int[] triplet, int[] target)
    {
        return target[0] >= triplet[0] && 
               target[1] >= triplet[1] && 
               target[2] >= triplet[2];
    }

    public boolean mergeTriplets(int[][] triplets, int[] target) 
    {
        int maxA=0, maxB=0, maxC=0;

        for(int[] triplet : triplets)
        {
            if(isValid(triplet, target))
            {
                maxA = Math.max(maxA, triplet[0]);
                maxB = Math.max(maxB, triplet[1]);
                maxC = Math.max(maxC, triplet[2]);
            }
        }

        return target[0] == maxA &&
               target[1] == maxB &&
               target[2] == maxC;
    }
}
