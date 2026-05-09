class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0 ; i < strs.size() ; i++){
            int l = strs.get(i).length();

            sb.append(Integer.toString(l) + "#" + strs.get(i));
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int sharp = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, sharp));
            i = sharp + 1;
            res.add(str.substring(i, i + length));
            i += length;
        }
        return res;
    }
}
