/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {

        intervals.sort(Comparator.comparingInt(a -> a.start));

        // 2. Check each adjacent pair for overlap
        for (int i = 1; i < intervals.size(); i++) {
            Interval prev = intervals.get(i - 1);
            Interval curr = intervals.get(i);

            // Back-to-back meetings like (0, 8) and (8, 10) do not conflict
            if (curr.start < prev.end) {
                return false;
            }
        }

        return true;

    }
}
