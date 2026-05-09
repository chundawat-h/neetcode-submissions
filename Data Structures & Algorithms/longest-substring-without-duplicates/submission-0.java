class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxWindow = 0;
        for(int i =0 ; i < s.length();i++){
            Set<Character> st = new HashSet<>();
            for(int j = i ; j < s.length(); j++){
                if (st.contains(s.charAt(j))){
                    break;
                }
                st.add(s.charAt(j));
                maxWindow = Math.max(j - i +1 , maxWindow);
            }
        }
        return maxWindow;
    }
}
