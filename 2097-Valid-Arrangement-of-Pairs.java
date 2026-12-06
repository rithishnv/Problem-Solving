class Solution {
    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer,List<Integer>> g=new HashMap<>();
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int[] pair:pairs){
            int u=pair[0];
            int v=pair[1];
            g.computeIfAbsent(u,k->new ArrayList<>()).add(v);
            hm.put(u,hm.getOrDefault(u,0)+1);
            hm.put(v,hm.getOrDefault(v,0)-1);
        }
        int start=pairs[0][0];
        for(int key:hm.keySet()){
            if(hm.get(key)==1){
                start=key;
                break;
            }
        }
        int[][] ans=new int[pairs.length][2];
        List<Integer> l=new ArrayList<>();
        dfs(start,g,l);
        Collections.reverse(l);
        for(int i=0;i<l.size()-1;i++){
            ans[i][0]=l.get(i);
            ans[i][1]=l.get(i+1);
        }
        return ans;
    }

    void dfs(int node,HashMap<Integer,List<Integer>> g,List<Integer> l){
        List<Integer> temp=g.get(node);
        while(temp!=null && !temp.isEmpty()){
            int adj=temp.remove(temp.size()-1);
            dfs(adj,g,l);
        }
        l.add(node);
    }
}