class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] output = new int[nums.length - k +1];
        for (int i =0 ; i < nums.length +1 - k ; i++){
            int temp = nums[i];
            for (int j = i;j < i+k; j++){
                if (nums[j]>temp){
                    temp = nums[j];
                }
            }
            output[i]=temp;
        }
        return output;
    }
}
