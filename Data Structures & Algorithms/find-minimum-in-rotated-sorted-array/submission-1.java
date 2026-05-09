class Solution {
    public int findMin(int[] nums) {
        int s = 0;
        int e = nums.length -1;
        int mid = s + (e-s)/2;
        if(nums[s]<nums[e]){
            return nums[s];
        }
        while(s<e){
            if (nums[mid]>nums[e]){
                s = mid+1;
            }
            else{
                e = mid;
            }
            mid = (s + (e-s)/2);
        }
        return nums[s];
    }     
}
