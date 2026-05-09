class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0 ;
        int l =0 ;
        int r= prices.length -1 ;
        while(l<prices.length -1 ){
            if(prices[r]-prices[l]>profit){
                profit = prices[r]- prices[l];
            }
            else{
                if (r>l){
                    r--;
                }
                else{
                    l++;
                    r= prices.length -1;
                }
            }
        }
        return profit ;
    }
}
