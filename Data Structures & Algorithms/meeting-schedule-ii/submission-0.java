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
    public int minMeetingRooms(List<Interval> intervals) {
        Collections.sort(intervals, (a, b) -> a.start - b.start);

        PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> a.end - b.end);
        int min = 0;
        for (Interval interval: intervals) {
            if (pq.isEmpty() || pq.peek().end > interval.start) {
                pq.add(interval);
            } else {
                pq.poll();
                pq.add(interval);
            }
            min = Math.max(min, pq.size());
        }
        return min;
    }
}
