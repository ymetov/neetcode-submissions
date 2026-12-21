class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int count = 0;
        int[] current = intervals[0];
        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];
            if (doesOverlap(current, next)) {
                count++;
                current = min(current, next);
            } else {
                current = next;
            }
        }
        return count;
    }

    public boolean doesOverlap(int[] a, int[] b) {
        return a[0] < b[1] && b[0] < a[1];
    }

    public int[] min(int[] a, int[] b) {
        return a[1] < b[1] ? a : b;
    }
}
