class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> output = new ArrayList<>();
        Arrays.sort(nums);
        int i = 0;
        int j = 1;
        int k = nums.length -1 ;
        while (i< k -1 ){
            if (nums[i] + nums[j] + nums[k] == 0){
                List<Integer> temp = new ArrayList<>();
                temp.add(nums[i]);
                temp.add(nums[j]);
                temp.add(nums[k]);
                if (!output.contains(temp)){
                    output.add(temp);
                }
                if (j <k-1 ){
                    j++;
                }
                else{
                    i++;
                    j= i+1;
                    k = nums.length - 1;
                }
            }
            else if (nums[i] + nums[j] + nums[k] > 0){
                k--;
                if (j >k-1 ){
                    j=i+1;
                }
            }
            else{
                if (j < k-1){
                    j++;
                }
                else{
                    i++;
                    j = i+1;
                    k = nums.length - 1;
                }
                
            }
        }
        return output ;
    }
}
