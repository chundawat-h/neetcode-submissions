class Solution {
    public int maxArea(int[] heights) {
        int i = 0 ;
        int j = heights.length -1 ;
        int max = 0 ;
        while (i < j) {
            if (heights[i]<heights[j]){
                if (heights[i]*(j-i)> max){
                    max = heights[i]*(j-i);
                }

                i++;
            }
            else{
                if (heights[j]*(j-i)> max){
                    max = heights[j]*(j-i);
                }
                j--;
            }
            
        }



        return max;     
    }
}
