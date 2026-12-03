class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        boolean[] row_flag = new boolean[m];
        boolean[] col_flag = new boolean[n];
        for(int i = 0;i < m;i++){
            for(int j = 0;j < n;j++){
                if(matrix[i][j] == 0){
                    row_flag[i] = true;
                    col_flag[j] = true;
                }
            }
        }
        for(int i = 0;i < m;i++){
            for(int j = 0;j <n;j++){
                if(row_flag[i]){
                    matrix[i][j] = 0;
                }
                if(col_flag[j]){
                    matrix[i][j] = 0;
                }
            }
        }

    }
}