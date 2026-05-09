class Solution {
    public int[] countBits(int n) {       
        int[] count=new int[n+1];
        for(int j = 0; j<=n;j++){
            count[j] = hammingWeight(j);
        }
        return count;
    }
    public int hammingWeight(int n) {
        int count =0;
        while(n>0){
            if((n&1)==1){
                count++;
            }
            n = n>>1;
        }
        return count;
    }
}
