class Solution {
    public void rotate(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        //Transpose
        for(int i = 0;i < m;i++){
            for(int j = 0;j < n;j++){
                if(j <= i - 1){
                    continue;
                }
                swap(matrix,i,j,j,i);
            }
        }
        //Reverse
        for(int i = 0;i <m;i++){
            reverse(matrix[i],0,n-1);
        }

        
    }
    public void swap(int[][] matrix,int i_1,int j_1,int i_2,int j_2){
        int temp = matrix[i_1][j_1];
        matrix[i_1][j_1] = matrix[i_2][j_2];
        matrix[i_2][j_2] = temp;
    }
    public void reverse(int[] matrix,int l,int r){
        while(l <= r){
            int temp = matrix[l];
            matrix[l] = matrix[r];
            matrix[r] = temp;
            l++;
            r--;
        }
    }
}