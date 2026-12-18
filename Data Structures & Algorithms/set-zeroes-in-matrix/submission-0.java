class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean firstRowZero = false;

        // 1. Record which rows and columns need to become 0
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (matrix[r][c] == 0) {
                    matrix[0][c] = 0; // mark column c
                    if (r == 0) {
                        firstRowZero = true; // mark row 0 separately
                    } else {
                        matrix[r][0] = 0; // mark row r
                    }
                }
            }
        }

        // 2. Zero out inner cells (rows 1..rows-1, cols 1..cols-1)
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) {
                    matrix[r][c] = 0;
                }
            }
        }

        // 3. Zero out column 0 if matrix[0][0] was marked
        if (matrix[0][0] == 0) {
            for (int r = 0; r < rows; r++) {
                matrix[r][0] = 0;
            }
        }

        // 4. Zero out row 0 if firstRowZero is true
        if (firstRowZero) {
            for (int c = 0; c < cols; c++) {
                matrix[0][c] = 0;
            }
        }
    }
}