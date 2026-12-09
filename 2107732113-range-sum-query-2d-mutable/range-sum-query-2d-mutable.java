class NumMatrix {
    private int[][] bit;
    private int[][] matrix;
    private int rows, cols;

    public NumMatrix(int[][] matrix) {
        rows = matrix.length;
        cols = matrix[0].length;

        this.matrix = new int[rows][cols];
        bit = new int[rows + 1][cols + 1];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                update(i, j, matrix[i][j]);
            }
        }
    }

    public void update(int row, int col, int val) {
        int difference = val - matrix[row][col];
        matrix[row][col] = val;

       
        for (int i = row + 1; i <= rows; i += i & -i) {
            for (int j = col + 1; j <= cols; j += j & -j) {
                bit[i][j] += difference;
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        return prefixSum(row2, col2)
             - prefixSum(row1 - 1, col2)
             - prefixSum(row2, col1 - 1)
             + prefixSum(row1 - 1, col1 - 1);
    }

    private int prefixSum(int row, int col) {
        int sum = 0;

        for (int i = row + 1; i > 0; i -= i & -i) {
            for (int j = col + 1; j > 0; j -= j & -j) {
                sum += bit[i][j];
            }
        }

        return sum;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * obj.update(row,col,val);
 * int param_2 = obj.sumRegion(row1,col1,row2,col2);
 */
