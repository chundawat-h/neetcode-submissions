class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> hm = new HashMap<>();
        int i =0;
        while(i<nums.length){
            if (hm.containsKey((nums[i]))){
                hm.put(nums[i],hm.get(nums[i])+1);
            }
            else{
                hm.put(nums[i],1);
            }
            i++;
        }
        int j =0;
        int[] res = new int[k];
        while(k>0){
            int maxfreq = 1;
            int maxfreqkey = 0;
            for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
                int key = entry.getKey();
                int value = entry.getValue();
                if (value >= maxfreq){
                    maxfreq=value;
                    maxfreqkey = key ;
                }
            }

            res[j]=(maxfreqkey);
            hm.remove(maxfreqkey);
            k--;
            j++;
        }
        return res;
    }
}
