class Solution {
    public void setZeroes(int[][] matrix) {

        boolean[] a = new boolean[matrix.length];
        boolean[] b = new boolean[matrix[0].length];

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[0].length; col++) {
                if (matrix[row][col] == 0) {
                    a[row] = true;
                    b[col] = true;
                }
            }
        }

        for (int row = 0; row < matrix.length; row++) {
            if(a[row]){
                for (int col = 0; col < matrix[0].length; col++){
                    matrix[row][col] = 0;
                }
            }
        }

        for (int col = 0; col < matrix[0].length; col++) {
            if(b[col]){
                for (int row = 0; row < matrix.length; row++){
                    matrix[row][col] = 0;
                }
            }
        }
    }
}