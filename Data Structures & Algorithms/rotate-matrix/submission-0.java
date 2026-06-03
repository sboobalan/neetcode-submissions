class Solution {
    public void rotate(int[][] matrix) {
        
        int temp = 0;
        int left = 0, right = matrix.length - 1, top = 0, bottom = matrix.length - 1 ;
        while (left < right) {
            top = left;
            bottom = right;  
            for (int i = 0; i < right - left; i++) {

                temp = matrix[top][left + i];
                matrix[top][left + i] = matrix[bottom - i][left];
                matrix[bottom - i][left] = matrix[bottom][right - i];
                matrix[bottom][right - i] = matrix[top + i][right];
                matrix[top + i][right] = temp;
            }
            right--;
            left++;
        }
    }
}
