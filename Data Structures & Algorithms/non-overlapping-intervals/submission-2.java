class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> (a[0] == b[0]) ? a[1] - b[1] : a[0] - b[0]);
        int currEnd = Integer.MIN_VALUE, result = 0;

        for (int i = 0; i < intervals.length; i++) {
            int[] interval = intervals[i];
            System.out.println(interval[0] + " " + interval[1] + " " + currEnd);
            if (interval[0] < currEnd) {
                result++;
                currEnd = Math.min(interval[1], currEnd);
            } else {
                currEnd = interval[1];
            }
        }

        return result;
    }
}
