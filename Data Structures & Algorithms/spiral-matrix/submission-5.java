class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int i = 0;
        int left = 0, right = matrix[0].length - 1;
        int top = 0, bottom = matrix.length - 1;

        while (left <= right && top <= bottom) {
            i = left;
            while (i <= right) {
                result.add(matrix[top][i++]);
            }
            top += 1;

            i = top;
            while (i <= bottom) {
                result.add(matrix[i++][right]);
            }
            right -= 1;

            if (left > right || top > bottom) break;

            i = right;
            while (i >= left) {
                result.add(matrix[bottom][i--]);
            }
            bottom -= 1;

            i = bottom;
            while (i >= top) {
                result.add(matrix[i--][left]);
            }
            left += 1;
        }

        return result;
    }
}
