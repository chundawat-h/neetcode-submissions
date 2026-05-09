class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int s1 = 0;
        int s2 = 0 ;
        int s = 0;
        int[] nums = new int[nums1.length+nums2.length];
        while(s1 < nums1.length && s2<nums2.length){
            if (nums1[s1]>nums2[s2]){
                nums[s]=nums2[s2];
                s2++;
            }
            else{
                nums[s] = nums1[s1];
                s1++;
            }
            s++;
        }
        while(s1 < nums1.length){
            nums[s]= nums1[s1];
            s1++;
            s++;
        }
        while(s2 < nums2.length){
            nums[s]= nums2[s2];
            s2++;
            s++;
        }
        System.out.println(Arrays.toString(nums));
        if(nums.length % 2 == 0){
            int mid1 = nums[nums.length/2];
            int mid2 = nums[nums.length/2 -1];
            return (mid1 + mid2)/2.0;
        }
        else{
            return nums[nums.length/2];
        }
    }
}
