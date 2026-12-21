class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[][] queriesWithIndex = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++) {
            queriesWithIndex[i] = new int[] {queries[i], i};
        }
        Arrays.sort(queriesWithIndex, (a, b) -> a[0] - b[0]);
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int[] res = new int[queries.length];
        int idx = 0;
        for (int[] query: queriesWithIndex) {
            while (idx < intervals.length && intervals[idx][0] <= query[0]) {
                pq.add(new int[] {intervals[idx][1] - intervals[idx][0] + 1, intervals[idx][1]});
                idx++;
            }

            while (!pq.isEmpty() && pq.peek()[1] < query[0]) {
                pq.poll();
            }

            res[query[1]] = pq.isEmpty() ? -1 : pq.peek()[0];
        }
        return res;
    }
}
