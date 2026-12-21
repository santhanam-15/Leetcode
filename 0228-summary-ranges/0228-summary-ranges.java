class Solution {
    public List<String> summaryRanges(int[] nums) {
        int l=nums.length ;
        if(l==0) return new ArrayList<>();
        List<String> res = new ArrayList<>();
        for(int i=0;i<l;i++){
            int s = nums[i];
            while(i+1<l && nums[i]+1==nums[i+1]) i++ ;
            if(s!=nums[i]) res.add(s+"->"+nums[i]);
            else res.add(String.valueOf(s));
        }        
        return res;
    }
}