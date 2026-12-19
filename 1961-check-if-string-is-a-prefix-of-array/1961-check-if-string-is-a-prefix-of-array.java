class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        String ans = "";

        for(String str : words){
            
            ans += str;
            if(s.length() == ans.length()){
                return s.equals(ans);
            }
        }

    return false;
    }
}