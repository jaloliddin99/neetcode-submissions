class Solution {
    public void rotate(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i; j < matrix.length; j++) {
                int value = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = value;
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length / 2; j++) {
                int holder = matrix[i][matrix.length - j - 1];
                matrix[i][matrix.length - j - 1] = matrix[i][j];
                matrix[i][j] = holder;
            }
        }
    }
}