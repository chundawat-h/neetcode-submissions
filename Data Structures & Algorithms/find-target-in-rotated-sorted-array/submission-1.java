class Solution {
    public int search(int[] nums, int target) {
        int s = 0;
        int e = nums.length -1;
        int mid = s + (e-s)/2;
        
        while(s<e){
            if (nums[mid]>nums[e]){
                s = mid+1;
            }
            else{
                e = mid;
            }
            mid = (s + (e-s)/2);
        }
    
        int l = 0;
        int h = nums.length-1;
        
        if(target>=nums[s] && target<=nums[h]){
            l = s;
            mid = l+ (h-l)/2;
            while(l<=h){
                if(nums[mid]==target){
                    return mid;
                }
                else if(nums[mid]>target){
                    h = mid-1;
                }
                else{
                    l = mid+1;
                }
                mid = l+ (h-l)/2;
            }
        }
        else{
            h = s-1;
            mid = l+ (h-l)/2;
            while(l<=h){
                if(nums[mid]==target){
                    return mid;
                }
                else if(nums[mid]>target){
                    h = mid-1;
                }
                else{
                    l = mid+1;
                }
                mid = l+ (h-l)/2;
            }
        }
        return -1;
            
    }
}
