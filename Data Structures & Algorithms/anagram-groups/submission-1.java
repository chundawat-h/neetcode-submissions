class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int l = strs.length ;
        HashMap<String , List<String>> hs = new HashMap<>(); 
        for( int i = 0 ; i < l ; i++){                   
            char[] arr1 = strs[i].toCharArray();
            Arrays.sort(arr1);
            String s1 = new String(arr1);
            if (hs.containsKey(s1)){
                hs.get(s1).add(strs[i]);
            }
            else {
                List<String> temp = new ArrayList<>();
                temp.add(strs[i]);
                hs.put(s1 , temp);
            }
        }    
        List<List<String>> res = new ArrayList<>(hs.values());
        
        return res;
    }
}
