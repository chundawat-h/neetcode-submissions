class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre = new int[nums.length];
        int[] post = new int[nums.length];
        pre[0]=1;
        post[nums.length-1] = 1;
        int i = 1 ;
        int j = nums.length -2 ;
        int com_pre = 1;
        int com_post = 1;
        while (i< nums.length){
            pre[i] = pre[i-1]*nums[i-1];
            post[j] = post[j+1]*nums[j+1];
            i++;
            j--;
        }
        System.out.println(Arrays.toString(pre));
        System.out.println(Arrays.toString(post));
        int[] res = new int[nums.length];
        for (int k =0 ; k < nums.length; k++){
            res[k] = pre[k]*post[k];
        }
        return res;


        
    }
}