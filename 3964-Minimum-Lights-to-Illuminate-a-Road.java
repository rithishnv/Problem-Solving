class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i=0; i<n; i++) {
            if(lights[i] > 0) {
                int start = Math.max(0, i - lights[i]);
                int end = Math.min(n-1, i + lights[i]);
                diff[start]++;
                diff[end+1]--;
            }
        }
        int ans = 0;
        int coverage = 0;
        for(int i=0; i<n; i++) {
            coverage += diff[i];
            if(coverage == 0) {
                ans++;
                int pos = Math.min(n-1, i+1);
                int start = Math.max(0, pos - 1);
                int end = Math.min(n-1, pos + 1);
                diff[start]++;
                diff[end+1]--;
                coverage++;
            }
        }
        return ans;
    }
}