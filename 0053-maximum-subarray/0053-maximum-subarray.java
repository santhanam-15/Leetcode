class Solution {
    public int maxSubArray(int[] nums) {
        int pre=nums[0],res=nums[0];
        for(int i=1;i<nums.length;i++){
            pre=Math.max(pre+nums[i],nums[i]);
            res=Math.max(res,pre);
        }
        return res;
    }
}