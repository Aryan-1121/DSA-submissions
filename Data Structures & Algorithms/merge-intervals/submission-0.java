class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        
        List<int[]> res = new ArrayList<>();
        int[] prev = intervals[0];

        for (int i = 1; i < intervals.length; i++) {

            if (prev[1] >= intervals[i][0]) {
                //  overlapping case -> needs to be merged
                prev[1] = Math.max(prev[1] , intervals[i][1]);
            } else {
                //  if no overlapping add it to result array
                res.add(prev);
                prev = intervals[i];
            }
        }

        res.add(prev);
        return res.toArray(new int[res.size()][]);
    }
}
