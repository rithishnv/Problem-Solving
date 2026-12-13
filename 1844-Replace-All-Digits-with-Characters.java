class Solution {
    public String replaceDigits(String s) {
        char[] a=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            a[i]=(char)(a[i-1]+Character.getNumericValue(a[i]));
        }
        return new String(a);
    }
}