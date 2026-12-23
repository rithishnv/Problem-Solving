class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] arr = new int[26];
        Arrays.fill(arr,-1);
        long res = 0;
        for (int i=0; i<n; i++){
            int j = s.charAt(i) - 'a';
            res += (long)(i-arr[j])*(n-i);
            arr[j]=i;
        }
        return res;
    }
}