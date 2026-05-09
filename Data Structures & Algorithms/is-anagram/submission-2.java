class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length()== t.length()){
            HashMap<Character ,Integer> hs = new HashMap<>();
            for (int i =0 ; i < s.length() ; i++){
                if (hs.containsKey(s.charAt(i))){
                    hs.put(s.charAt(i) , hs.get(s.charAt(i))+1);
                }
                else {
                    hs.put(s.charAt(i) , 1);
                }
            }

            for ( int j = 0 ; j < s.length() ; j++){
                if (hs.containsKey(t.charAt(j))){
                    hs.put(t.charAt(j) , hs.get(t.charAt(j))-1);
                }
                else return false;
            }

            List<Integer> values = new ArrayList<>(hs.values());
            for (int k =0 ; k < hs.size(); k++){
                if ( values.get(k)!=0) return false;
            }
            

            return true;




        }
        else return false;

    }
}
