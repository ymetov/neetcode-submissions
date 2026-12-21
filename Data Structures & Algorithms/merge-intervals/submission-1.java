class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> newIntervals = new LinkedList<>();

        for (int[] interval: intervals) {
            if (newIntervals.isEmpty() || 
            !doesOverlap(interval, newIntervals.get(newIntervals.size() - 1))) {
                newIntervals.add(interval);
            } else {
                newIntervals.set(newIntervals.size() - 1, merge(interval, newIntervals.get(newIntervals.size() - 1)));
            }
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
