class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (List<Integer> edge : pairs) {
            int u = edge.get(0);
            int v = edge.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
       for(int i=0; i<n; i++){
            if(visited[i]){
                continue;
            }
            List<Integer> indices = new ArrayList<>();
            List<Character> chars = new ArrayList<>();
            queue.add(i);
            visited[i] = true;
            while(!queue.isEmpty()){
                int index = queue.poll();
                indices.add(index);
                chars.add(s.charAt(index));
                for(int neigh: adj.get(index)){
                    if(!visited[neigh]){
                        visited[neigh] = true;
                        queue.add(neigh);
                    }
                }
            }
            Collections.sort(indices);
            Collections.sort(chars);
            for(int j=0; j<indices.size(); j++){
                sb.setCharAt(indices.get(j), chars.get(j));
            }
       }
        return sb.toString();
    }
}