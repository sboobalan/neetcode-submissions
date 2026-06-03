class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        List<Integer> result = new ArrayList<>();
        int right = n - 1, left = 0, top = 0, bottom = m - 1;
        int pointer = 0;

        while (left <= right && top <= bottom) {
            pointer = left;
            while (pointer <= right) {
                result.add(matrix[top][pointer++]);
            }
            pointer = ++top;
            while (pointer <= bottom) {
                result.add(matrix[pointer++][right]);
            }
            pointer = --right;

            if (!(left <= right && top <= bottom)) break;
            
            while (pointer >= left) {
                result.add(matrix[bottom][pointer--]);
            }
            
            pointer = --bottom;
            while (pointer >= top) {
                result.add(matrix[pointer--][left]);
            }
            ++left;
        }
        return result;

    }
}
