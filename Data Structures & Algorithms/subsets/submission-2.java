class Solution {
    List<List<Integer>> res =  new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        bt(nums,0,new ArrayList<>());
        return res;
    }

    public void bt(int[] nums, int i , List<Integer> curr){
        if(i==nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }
        bt(nums,i+1,curr);
        curr.add(nums[i]);
        bt(nums,i+1,curr);
        curr.remove(curr.size()-1);
        
    }
}
