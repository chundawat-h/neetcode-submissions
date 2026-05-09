class Solution {
    public int trap(int[] height) {
        int[] leftmax = new int[height.length];
        int[] rightmax = new int[height.length];
        int max = height[0];
        int output =0;
        for (int i = 0 ; i < height.length ;i++){
            if (height[i]>max){
                max = height[i];
                leftmax[i]= max;
            }
            else leftmax[i] = max ;
        }
        max = height[height.length -1 ];
        for (int i =(height.length-1) ; i>= 0;i--){
            if (height[i]>max){
                max = height[i];
                rightmax[i]= max;
            }
            else rightmax[i] = max ;
        }

        for (int k =0 ; k < height.length ; k++){
            if (leftmax[k]<rightmax[k]){
                output += leftmax[k]-height[k];
            }
            else{
                output += rightmax[k] - height[k];
            }
        }

        return output;
    }
}
