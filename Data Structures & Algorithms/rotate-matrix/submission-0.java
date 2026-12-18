class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: Reverse the matrix vertically (swap top rows with bottom rows)
        for (int top = 0, bottom = n - 1; top < bottom; top++, bottom--) {
            int[] temp = matrix[top];
            matrix[top] = matrix[bottom];
            matrix[bottom] = temp;
        }

        // Step 2: Transpose the matrix (swap across the main diagonal)
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }
}
