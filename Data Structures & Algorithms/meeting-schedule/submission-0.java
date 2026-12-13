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
        Collections.sort(intervals, (a, b) -> a.start - b.start);
        for (int i = 0; i < intervals.size() - 1; i++) {
            if (doesOverlap(intervals.get(i), intervals.get(i + 1))) {
                return false;
            }
        }
        return true;
    }

    public boolean doesOverlap(Interval a, Interval b) {
        return a.start < b.end && b.start < a.end;
    }
}
