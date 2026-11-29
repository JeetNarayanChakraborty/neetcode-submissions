class Solution 
{
    private int[][] dp;

    private int calDistance(String word1, String word2, 
                            int i, int j, int m, int n)
    {
        if(i == m && j == n) return 0;
        if(i == m) return n-j;
        if(j == n) return m-i;

        if(dp[i][j] != -1) return dp[i][j];

        if(word1.charAt(i) == word2.charAt(j))
        {
            return dp[i][j] = calDistance(word1, word2, i+1, j+1, m, n);
        }

        dp[i][j] = 1 + Math.min(calDistance(word1, word2, i, j+1, m, n),
                   Math.min(calDistance(word1, word2, i+1, j, m, n),
                            calDistance(word1, word2, i+1, j+1, m, n)));
        
        return dp[i][j];
    }

    public int minDistance(String word1, String word2) 
    {
        int m=word1.length(), n=word2.length();

        dp = new int[m][n];
        for(int[] row : dp) Arrays.fill(row, -1);

        return calDistance(word1, word2, 0, 0, m, n);
    }
}




