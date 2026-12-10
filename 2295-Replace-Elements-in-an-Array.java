class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int[] ar:operations){
            map.put(ar[1],map.get(ar[0]));
            map.remove(ar[0]);
        }
       for(int i:map.keySet()){
        nums[map.get(i)]=i;
       }
        return nums;
    }
}