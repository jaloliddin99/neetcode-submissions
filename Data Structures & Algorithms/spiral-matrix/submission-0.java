class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> myIntegerList = new ArrayList<>();
        return spiral(matrix, myIntegerList);
    }

    public List<Integer> spiral(int[][] matrix, List<Integer> myIntegerList) {
        if (matrix.length == 1) {
            for (int i = 0; i < matrix[0].length; i++) {
                myIntegerList.add(matrix[0][i]);
            }
            return myIntegerList;
        }

        for (int i = 0; i < matrix[0].length; i++) {
            myIntegerList.add(matrix[0][i]);
        }
        int[][] newMatrix = anticlockwiseRotatedMatrix(matrix);
        spiral(newMatrix, myIntegerList);

        return myIntegerList;
    }

    private int[][] anticlockwiseRotatedMatrix(int[][] matrix) {

        int m = matrix.length - 1;
        int n = matrix[0].length;
        int[][] rotatedMatrix = new int[n][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                rotatedMatrix[n - j - 1][i] = matrix[i + 1][j];
            }
        }

        return rotatedMatrix;
    }

}