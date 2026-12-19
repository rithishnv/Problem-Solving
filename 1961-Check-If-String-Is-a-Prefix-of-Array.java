class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        int n=s.length();
        for(String str:words){
            for(char t:str.toCharArray()){
                if(i==n || !(s.charAt(i)==t)){
                    return false;
                }
                i++;
            }
            if(i==n){
                return true;
            }
        }
        return i==n;
    }
}