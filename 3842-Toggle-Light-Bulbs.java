class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[101];
        List<Integer> res=new ArrayList<>();
        for(int i:bulbs){
            arr[i]++;
        }
        for(int i=1;i<101;i++){
            if(arr[i]%2!=0){
                res.add(i);
            }
        }
        return res;
    }
}