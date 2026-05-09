class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length()!= t.length()) return false;
        int[] Salpha = new int[26];
        int[] Talpha = new int[26];
        for (int i = 0 ; i < s.length();i++){
            Salpha[s.charAt(i) -'a']++;
            Talpha[t.charAt(i) -'a']++;
        }
    
        return (Arrays.equals(Salpha,Talpha));

    }
}
