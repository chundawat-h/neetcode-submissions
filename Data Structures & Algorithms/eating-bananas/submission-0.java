class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxb = 0;
        for(int i = 0 ; i < piles.length ; i++){
            if(piles[i]>maxb){
                maxb= piles[i];
            }
        }

        int s = 1;
        int e = maxb;
        int mid = s+ (e-s)/2;
        int res=e;
        while(s<=e){
            int temph = 0;
            for(int i=0; i <piles.length;i++){
                temph+=(piles[i]+mid-1)/mid;
            }
            if(temph<=h){
                res = mid;
                e = mid -1 ;
            }
            else {
                s = mid + 1;
            }
            
            mid = s+ (e-s)/2;

        }
        return res;
    }
}
