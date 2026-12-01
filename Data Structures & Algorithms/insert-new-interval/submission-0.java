class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        int[][] finalIntervals = new int[intervals.length + 1][2];
        
        for(int i = 0; i < intervals.length; i++){
            finalIntervals[i][0] = intervals[i][0];
            finalIntervals[i][1] = intervals[i][1];
        }

        finalIntervals[intervals.length][0] = newInterval[0];
        finalIntervals[intervals.length][1] = newInterval[1];
        
        Arrays.sort(finalIntervals, Comparator.comparingInt(a -> a[0]));

        List<int[]> res = new ArrayList<>();
        res.add(finalIntervals[0]);

         for (int i = 1; i < finalIntervals.length; i++) {

            int[] previous = res.get(res.size() - 1);
            int[] current = finalIntervals[i];

            if (previous[1] >= current[0]) {
                previous[1] = Math.max(previous[1], current[1]);
            } else {
                res.add(current);
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}