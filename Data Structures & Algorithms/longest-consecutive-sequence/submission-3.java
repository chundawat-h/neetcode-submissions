class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0){
            return 0;
        }
        int maxCount = 1;
        int count =1 ;
        HashSet<Integer> hs = new HashSet<>();
        for (int n : nums){
            hs.add(n);
        }
        for (int i =0 ; i < nums.length ; i ++){
            if (! hs.contains(nums[i]-1)){
                count = 1;
                int curr = nums[i];
                while(hs.contains(curr+1)){
                    curr++;
                    count++;
                }
                if (count > maxCount){
                    maxCount = count;
                }
            }
            
            
        }
        return maxCount ;
        
    }
}
