class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre =new int[n];
        for(int []edge:edges)
        {
            int u=edge[0];
            int v=edge[1];
            pre[v]|=(1<<u);
        }
        int size=1<<n;
        int[]dp=new int[size];
        Arrays.fill(dp,-1);
        dp[0]=0;
        for(int i=0;i<size;i++)
        {
            if(dp[i]==-1)
            {
                continue;
            }
            int pos=Integer.bitCount(i)+1;
            for(int j=0;j<n;j++)
            {
                if((i & (1<<j))!=0)
                    continue;
                if((i&pre[j])==pre[j])
                {
                    int ni=i|(1<<j);
                    int prof=dp[i]+score[j]*pos;
                    dp[ni]=Math.max(dp[ni],prof);

                }
            }
        }
        return dp[size-1];
    }
}