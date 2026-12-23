class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        Map<Integer,Integer> row = new HashMap<>();
        Map<Integer,Integer> col = new HashMap<>();
        for(int[] i : indices){
            row.put(i[0],row.getOrDefault(i[0],0)+1);
            col.put(i[1],col.getOrDefault(i[1],0)+1);
        }
        int res=0;
        for(int i=0;i<m;i++){
            int rval=row.getOrDefault(i, 0); 
            for(int j=0;j<n;j++){
                int val = rval+col.getOrDefault(j, 0);
                if(val%2==1){
                    res++;
                } 
            }
        }
        return res;
    }
}