class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);

        // 2. Compare each interval with the last merged interval
        for (int i = 1; i < intervals.length; i++) {
            int[] current = intervals[i];
            int[] last = result.get(result.size() - 1);

            if (current[0] <= last[1]) {
                // Overlapping: extend the end of the last interval
                last[1] = Math.max(last[1], current[1]);
            } else {
                // Non-overlapping: add current interval as-is
                result.add(current);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
