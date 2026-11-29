class Solution 
{
    private int calDistance(String word1, String word2, 
                            int i, int j, int m, int n)
    {
        if(i == m && j == n) return 0;
        if(i == m) return n-j;
        if(j == n) return m-i;

        if(word1.charAt(i) == word2.charAt(j))
        {
            return calDistance(word1, word2, i+1, j+1, m, n);
        }

        return 1 + Math.min(calDistance(word1, word2, i, j+1, m, n),
                   Math.min(calDistance(word1, word2, i+1, j, m, n),
                            calDistance(word1, word2, i+1, j+1, m, n)));
    }

    public int minDistance(String word1, String word2) 
    {
        return calDistance(word1, word2, 0, 0, word1.length(), word2.length());
    }
}
