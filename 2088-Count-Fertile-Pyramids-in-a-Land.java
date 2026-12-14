class Solution {
    public int countPyramids(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] arr=new int[n][m];
        int res=0;;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0)
                    arr[i][j]=-1;
                else if(i==n-1 || j==0 || j==m-1)
                    arr[i][j]=0;
                else{
                    arr[i][j]=Math.min(arr[i+1][j-1],
                    Math.min(arr[i+1][j],arr[i+1][j+1]))+1;
                    res+=arr[i][j];
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0)
                    arr[i][j]=-1;
                else if(i==0 || j==0 || j==m-1)
                    arr[i][j]=0;
                else{
                    arr[i][j]=Math.min(arr[i-1][j-1],
                    Math.min(arr[i-1][j],arr[i-1][j+1]))+1;
                    res+=arr[i][j];
                }
            }
        }
        return res;
    }
}