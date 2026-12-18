class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int removals = 0;
        int prevEnd = intervals[0][1];

        // 2. Greedily keep the interval that ends earlier on overlap
        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];

            if (start >= prevEnd) {
                // Non-overlapping (touching endpoints like [1,2] and [2,4] are allowed)
                prevEnd = end;
            } else {
                // Overlapping: remove the one with the larger end time
                removals++;
                prevEnd = Math.min(prevEnd, end);
            }
        }

        return removals;
        
    }
}
