class Solution {
    public long maxProduct(int[] nums) {
        long m1 = Long.MIN_VALUE;
        long m2 = Long.MIN_VALUE;
        for (int num : nums) {
            long abs = Math.abs((long)num);
            if (abs>m1) {
                m2=m1;
                m1=abs;
            } 
            else if(abs>m2) {
                m2=abs;
            }
        }
        return m1*m2*100000;
    }
}