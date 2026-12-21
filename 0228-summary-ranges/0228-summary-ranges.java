class Solution {
    public List<String> summaryRanges(int[] nums) {
        int l=nums.length ;
        if(l==0) return new ArrayList<>();
        int s=nums[0];
        List<String> res = new ArrayList<>();
        int i=1,c=0;
        StringBuilder temp = new StringBuilder();
        while(i<l){
            if(nums[i]==nums[i-1]+1){
                c++;
            }else{
                if(c==0){
                    res.add(String.valueOf(nums[i-1]));
                }
                else{
                    temp.append(s);
                    temp.append("->");
                    temp.append(s+c);
                    res.add(temp.toString());
                    temp.setLength(0);
                }
                s = nums[i]; 
                c = 0;
            }
            i++;
        }
        if (c == 0) {
            res.add(String.valueOf(s));
        } else {
            temp.append(s).append("->").append(s + c);
            res.add(temp.toString());
        }
        
        return res;
    }
}