class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int index = 0;
        
        while (index < intervals.length && intervals[index][1] < newInterval[0]) {
            result.add(intervals[index]);
            index++;
        }

        int[] interval = new int[]{newInterval[0], newInterval[1]};

        while(index < intervals.length && interval[1] >= intervals[index][0]) {
            interval[0] = Math.min(intervals[index][0], interval[0]);
            interval[1] = Math.max(intervals[index][1], interval[1]);
            index++;
        }
        result.add(interval);

        while (index < intervals.length) {
            result.add(intervals[index++]);
        }
        int[][] resultArray = new int[result.size()][2];
        for (int i = 0; i < result.size(); i++) {
            resultArray[i] = result.get(i);
        }

        return resultArray;
    }
}
