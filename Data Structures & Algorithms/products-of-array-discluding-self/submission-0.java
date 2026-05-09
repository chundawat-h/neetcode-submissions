class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product_temp = 1;
        int product = 1;
        int count=0;
        for(int i = 0 ; i <  nums.length ; i++){
            if (nums[i]!= 0){
                product_temp  = product_temp * nums[i];
                product  = product * nums[i];
            }
            else{
                product = 0 ;
                count++;
            }
        }
        int[] output = new int[nums.length] ;
        if( product != 0 ){
            for(int i = 0 ; i <  nums.length ; i++){                
                    output[i] = product/nums[i];
                } 
        }
        else{
            for(int i = 0 ; i <  nums.length ; i++){                
                if (count<=1){
                    if (nums[i]!=0){
                        output[i] = 0;
                    }
                    else{
                        output[i] = product_temp;
                    }
                }
                else{
                    output[i] = 0;
                }
            }
        }
        return output;

        
    }
}