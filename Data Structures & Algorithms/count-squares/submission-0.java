class CountSquares 
{
    private final int[][] pointCounts; // Frequency grid for 0 <= x, y <= 1000
    private final List<int[]> uniquePoints; // Stores distinct points for fast iteration

    public CountSquares() 
    {
        pointCounts = new int[1001][1001];
        uniquePoints = new ArrayList<>();
    }

    public void add(int[] point) 
    {
        int x = point[0];
        int y = point[1];

        // Only add to list the first time we see this coordinate
        if(pointCounts[x][y] == 0) 
        {
            uniquePoints.add(new int[]{x, y});
        }

        pointCounts[x][y]++;
    }

    public int count(int[] point) 
    {
        int x1 = point[0];
        int y1 = point[1];
        int totalSquares = 0;

        // Treat every existing point (x3, y3) as the opposite diagonal corner
        for(int[] p : uniquePoints) 
        {
            int x3 = p[0];
            int y3 = p[1];

            // Must form a valid square diagonal (equal width/height, non-zero area)
            if(x1 != x3 && Math.abs(x1 - x3) == Math.abs(y1 - y3)) 
            {
                // Multiply frequencies of the 3 required corners: (x3,y3), (x1,y3), (x3,y1)
                totalSquares += pointCounts[x3][y3] 
                              * pointCounts[x1][y3] 
                              * pointCounts[x3][y1];
            }
        }

        return totalSquares;
    }
}




