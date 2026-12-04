class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length()-1;
        int i=0;
        while(i<=n){
            if(s.charAt(i)==s.charAt(n)){
                return i;
            }
            i++;
            n--;
        }
        return -1;
    }
}