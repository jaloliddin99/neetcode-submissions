class Solution {
    public int[][] merge(int[][] intervals) {

        List<int[]> res = new ArrayList<>();

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        res.add(intervals[0]);

        for (int i = 1; i < intervals.length; i++) {

            int[] previous = res.get(res.size() - 1);
            int[] current = intervals[i];

            if (previous[1] >= current[0]) {
                previous[1] = Math.max(previous[1], current[1]);
            } else {
                res.add(current);
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}