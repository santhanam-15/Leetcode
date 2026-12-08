class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder res = new StringBuilder();
        int len=Integer.MAX_VALUE;
        for(String i : strs){
            len=Math.min(i.length(),len);
        }
        int i=0;
        while(i<len){
            char k='\0';
            for(String s : strs){
                if(k=='\0'){
                    k=s.charAt(i);
                }
                if(k!=s.charAt(i)){
                    return i==0 ? "" : s.substring(0,i);
                }
            }
            res.append(k);
            i++;
        }
        return i==0 ? "" : strs[0].substring(0,i);
    }
}