class Solution {
    public int secondHighest(String st) {
        int s1=-1,s2=-1;
        for(char i:st.toCharArray())
        if(Character.isDigit(i)){
            int a=i-'0';
            if(a>s1){
                s2=s1;
                s1=a;
            }
            else if(a>s2 && a<s1){
                s2=a;
            }
        }
        return s2;
    }
}