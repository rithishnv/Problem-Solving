class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int i=1;
        int prev = nums[0];
        int ans = 1;
        int j=0;
        boolean flag = false;
        int indx = -1;
        while(i<n){
            int x = nums[i];
            if(x>=prev){
                prev=x;
                i++;
            }
            else if(flag==false){
                flag = true;
                indx = i;
                i++;
            }
            else{
                ans = Math.max(ans,i-j);
                flag = false;
                j=indx;
                prev = nums[indx];
                i=indx+1;
            }
        }
        ans = Math.max(ans,i-j);

        i=n-2;
        j=n-1;
        prev = nums[n-1];
        flag = false;
        indx = -1;

        while(i>=0){
            int x = nums[i];
            if(x<=prev){
                i--;
                prev=x;
            }
            else if(flag == false){
                flag = true;
                indx = i;
                i--;
            }
            else{
                ans = Math.max(j-i,ans);
                flag = false;
                j=indx;
                i=indx-1;
                prev = nums[indx];
            }
        }

        ans = Math.max(ans,j-i);
        return ans;
    }
}