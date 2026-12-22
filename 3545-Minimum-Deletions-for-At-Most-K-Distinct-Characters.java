class Solution {
    public int minDeletion(String s, int k) {
        int[] arr=new int[26];
        int u=0;
        int res=0;
        for(char i:s.toCharArray()){
            if(arr[i-'a']++==0){
                u++;
            }
        }
        if(u<=k){
            return 0;
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i:arr){
            if(i>0){
                pq.add(i);
            }
        }
        while(u>k){
            res+=pq.poll();
            u--;
        }
        return res;
    }
}