class Solution {
    public int maxArea(int[] heights) {
        int result = Integer.MIN_VALUE;

        for (int i = 0; i < heights.length; i++) {
            for (int j = i + 1; j < heights.length; j++) {
                int distance = j - i;
                int height = Math.min(heights[i], heights[j]);
                result = Math.max(result, distance * height);
            }
        }

        return result;
    }
}
