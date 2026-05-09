class Solution {
    public int longestConsecutive(int[] nums) {
        int maxCount = 1;
        int count =1 ;
        if (nums.length == 0){
            return 0;
        }
        Arrays.sort(nums);
        for (int i =0 ; i < nums.length -1 ; i++){
            if (nums[i+1] == nums[i]+1){
                count +=1;
            }
            else if (nums[i+1] == nums[i]){
                count = count ;
            }
            else count = 1 ;
            if (count > maxCount ){
                
                maxCount = count ;
            }

        }
        return maxCount ;
    }
}
