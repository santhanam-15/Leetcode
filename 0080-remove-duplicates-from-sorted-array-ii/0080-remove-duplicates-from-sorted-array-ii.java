class Solution {
    public int removeDuplicates(int[] nums) {
        int res=0;
        for(int i=0;i<nums.length;i++){
            int s=nums[i];
            boolean c=true;
            nums[res++] = s;
            while(i+1<nums.length && nums[i+1]==s){
                i++;
                if(c){
                    nums[res++]=nums[i];
                    c=false;
                }
            }
        }
        return res;
    }
}