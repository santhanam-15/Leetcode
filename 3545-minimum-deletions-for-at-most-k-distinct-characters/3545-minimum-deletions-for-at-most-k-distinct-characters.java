class Solution {
    public int minDeletion(String s, int k) {
        int[] temp = new int[26];
        int res=0;
        for(char i : s.toCharArray()){
            temp[i-'a']++;
        }
        Arrays.sort(temp);
        for(int i=25 ;i>25-k;i--){
            if(temp[i]!=0){
                res+=temp[i];
            }
        }
        return s.length()-res;
    }
}