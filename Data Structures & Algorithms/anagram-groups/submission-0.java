class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        int l = strs.length ;
        int[] track = new int[l];       
        for( int i = 0 ; i < l ; i++){
            if (track[i]!=1){
                track[i]=1;
                List<String> temp = new ArrayList<>();
                temp.add(strs[i]);
                for ( int j = i+1 ; j < l ; j++){
                    if (strs[i].length()== strs[j].length()){
                        char[] arr1 = strs[i].toCharArray();
                        Arrays.sort(arr1);
                        char[] arr2 = strs[j].toCharArray();
                        Arrays.sort(arr2);
                        String s1 = new String(arr1);
                        String s2 = new String(arr2);
                        if (s1.equals(s2)){
                            
                            track[j]=1;
                            temp.add(strs[j]);
                        }
                        else continue;

                    }
                    else continue;
                }
                res.add(temp);
            }
            else continue;
        }
        return res;
    }
}
