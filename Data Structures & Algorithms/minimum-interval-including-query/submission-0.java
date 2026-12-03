class Solution 
{
    public int[] minInterval(int[][] intervals, int[] queries) 
    {
        int intervalIndex=0, numIntervals=intervals.length, numQueries=queries.length;
        int[] results = new int[numQueries];

        // Pairs each query with its original index to restore the order later
        int[][] sortedQueries = new int[numQueries][2];

        for(int i=0; i<numQueries; i++) 
        {
            sortedQueries[i][0] = queries[i]; // Query value
            sortedQueries[i][1] = i;          // Original index
        }

        // Sort intervals by start time, and sort queries by their value
        Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));
        Arrays.sort(sortedQueries, Comparator.comparingInt(query -> query[0]));

        // Min-Heap stores [intervalLength, intervalEnd], ordered by shortest length
        PriorityQueue<int[]> activeIntervals = new PriorityQueue<>(
            Comparator.comparingInt(entry -> entry[0])
        );

        // Process each query from smallest to largest
        for(int[] query : sortedQueries) 
        {
            int queryPoint = query[0];
            int originalIndex = query[1];

            // Add all intervals that start on or before the current query point
            while(intervalIndex < numIntervals && intervals[intervalIndex][0] <= queryPoint) 
            {
                int start = intervals[intervalIndex][0];
                int end = intervals[intervalIndex][1];
                int length = end - start + 1;

                activeIntervals.offer(new int[]{length, end});
                intervalIndex++;
            }

            // Remove intervals from the top of the heap that ended before the query point
            while(!activeIntervals.isEmpty() && activeIntervals.peek()[1] < queryPoint) 
            {
                activeIntervals.poll();
            }

            // The top of the heap is the shortest valid interval
            if(activeIntervals.isEmpty()) results[originalIndex] = -1;  
            else results[originalIndex] = activeIntervals.peek()[0];
        }

        return results;
    }
}





