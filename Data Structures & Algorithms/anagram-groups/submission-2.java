class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int l = strs.length ;
        HashMap<String , List<String>> hs = new HashMap<>(); 
        for( int i = 0 ; i < l ; i++){                   
            int[] count = new int[26];
            for (int j = 0 ; j < strs[i].length();j++){
                count[strs[i].charAt(j) -'a']++;
            }
            String key = Arrays.toString(count);
            hs.putIfAbsent(key , new ArrayList<>());
            hs.get(key).add(strs[i]);
            }    
            List<List<String>> res = new ArrayList<>(hs.values());
            
            return res;
    }
}
