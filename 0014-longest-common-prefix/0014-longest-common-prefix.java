class Solution {
    public String longestCommonPrefix(String[] strs) {
        String str = "";
        for(int i=0; i<strs[0].length(); i++){
            char ch = strs[0].charAt(i);
            for(int j=0 ;j<strs.length;j++){
               if (i >= strs[j].length()) {
                      return str;
                }

                if (strs[j].charAt(i) != ch) {
                       return str;
                }
            }
            str =str+ ch;
        }
        return str;
    }
}