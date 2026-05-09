class Solution {
    public int missingNumber(int[] nums) {
        int res1 = 0;
        for(int i=0;i<=nums.length;i++){
            res1 = res1^i;
        }     
        int res2 = 0;
        for(int n:nums){
            res2 = res2^n;
        }
        return res1^res2;
    }
}
