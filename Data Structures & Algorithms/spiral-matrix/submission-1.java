class Solution 
{
    public List<Integer> spiralOrder(int[][] mat) 
    {
        int m=mat.length, n=mat[0].length, top=0, left=0, bottom=m-1, right=n-1;
        List<Integer> ans = new ArrayList<>();
        
        while(top <= bottom && left <= right) 
        {
            for(int i=left; i<=right; i++)
            {
                ans.add(mat[top][i]);
            }
                
            top++;

            for(int i=top; i<=bottom; i++)
            {
                ans.add(mat[i][right]);
            } 

            right--;

            if(top <= bottom) 
            {
                for(int i=right; i>=left; i--)
                {
                    ans.add(mat[bottom][i]);
                }
                
                bottom--;
            }

            if(left <= right) 
            {
                for(int i=bottom; i>=top; i--)
                {
                    ans.add(mat[i][left]);
                }

                left++;
            }
        }

        return ans;
    }
}