class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        for( int i=0;i<n;i++){
            for( int j=i;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;

            }
        }
       
        for( int i=0;i<n;i++){
             int l=0;
             int k=n-1;
            while(l<k){
                int temp=matrix[i][l];
            matrix[i][l]=matrix[i][k];
            matrix[i][k]=temp;
            
            l++;
            k--;
            }
            
            
        }
         
    }
}