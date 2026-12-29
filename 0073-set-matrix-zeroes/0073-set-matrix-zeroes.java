class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        boolean FRowZero = false;
        boolean FColZero = false;

        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                if(matrix[row][col] == 0){
                    if(row == 0) FRowZero = true;
                    if(col == 0) FColZero = true;

                    matrix[0][col] = 0;
                    matrix[row][0] = 0;
                }
            }
        }

        for(int row=1; row < n; row++){
            for(int col =1; col < m; col++){
                if(matrix[0][col]==0 || matrix[row][0] == 0){
                    matrix[row][col] = 0;
                }
            }
        }

        if(FRowZero){
            for(int col = 0; col < m; col++){
                matrix[0][col] = 0;
            }
        }

        if(FColZero){
            for(int row = 0; row < n; row++){
                matrix[row][0] = 0;
            }
        }
    }
}