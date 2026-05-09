class Solution {
    public int lengthOfLongestSubstring(String s) {
        // cws , max window        
        int maxWindow =0 ;
        Set<Character> st = new HashSet<>();        
        int l = 0  ;
        int r = 0 ;
        while (r < s.length()){            
            
            while(st.contains(s.charAt(r)) && l < s.length()){
                st.remove(s.charAt(l)); 
                l++;                             
            }
            st.add(s.charAt(r));            
            r++;
            if ( r - l +1 > maxWindow){
                maxWindow = r - l ;
            }
        }

        return maxWindow;

        
    }
}
