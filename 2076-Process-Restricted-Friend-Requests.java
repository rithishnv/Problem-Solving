class Solution {
    int[] p;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int a = find(requests[i][0]), b = find(requests[i][1]);
            boolean ok = true;
            if (a != b) {
                for (int j = 0; j < restrictions.length; j++) {
                    int x = find(restrictions[j][0]), y = find(restrictions[j][1]);
                    if ((x == a && y == b) || (x == b && y == a)) {
                        ok = false;
                        break;
                    }
                }
            }
            if (ok){
                p[a] = b;
            }
            ans[i] = ok;
        }
        return ans;
    }

    public int find(int x) {
        if (p[x] != x){
            p[x] = find(p[x]);
        }
        return p[x];
    }
}