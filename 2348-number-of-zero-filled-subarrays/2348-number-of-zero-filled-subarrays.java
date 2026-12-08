class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long res=0,c=0;
        for(int i: nums){
            if(i==0){
                c++;
                res=res+c;
            }else if(i!=0){
                c=0;
            }
        }
        return res;
    }
}