class Solution {
    public int reverseBits(int n) {
        int res = 0;
        int i = 31;
        while(i>=0){
            res = res<<1;
            res = res|(n&1);
            n = n>>1;
            i--;
        }
        return res;
    }
}
