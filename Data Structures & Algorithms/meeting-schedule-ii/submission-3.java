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
        int min = 0;
        Collections.sort(intervals, (a, b) -> a.start - b.start);
        PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> a.end - b.end);
        for (Interval interval: intervals) {
            if (pq.isEmpty() || pq.peek().end > interval.start) {
                pq.add(interval);
            } else {
                pq.poll();
                pq.add(interval);
            }
            min = Math.max(pq.size(), min);
        }
        min = Math.max(pq.size(), min);
        return min;
    }
}
