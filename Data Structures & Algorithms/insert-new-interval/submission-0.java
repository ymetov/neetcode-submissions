class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> newIntervals = new LinkedList<>();
        int i = 0;
        while (i < intervals.length && intervals[i][1] < newInterval[0]) {
            newIntervals.add(intervals[i]);
            i++;
        }

        while (i < intervals.length && doesOverlap(newInterval, intervals[i])) {
            newInterval = merge(newInterval, intervals[i]);
            i++;
        }
        newIntervals.add(newInterval);

        while (i < intervals.length) {
            newIntervals.add(intervals[i]);
            i++;
        }

        int[][] res = new int[newIntervals.size()][2];
        for (int j = 0; j < res.length; j++) {
            res[j][0] = newIntervals.get(j)[0];
            res[j][1] = newIntervals.get(j)[1];
        }    
        return res;
    }

    public boolean doesOverlap(int[] a, int[] b) {
        return a[0] <= b[1] && b[0] <= a[1];
    }

    public int[] merge(int[] a, int[] b) {
        int[] merged = new int[2];
        merged[0] = Math.min(a[0], b[0]);
        merged[1] = Math.max(a[1], b[1]);
        return merged;
    }
}
