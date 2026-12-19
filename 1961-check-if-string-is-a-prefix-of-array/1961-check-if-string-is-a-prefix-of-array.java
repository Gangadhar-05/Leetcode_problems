class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(String word:words){
            sb.append(word);
            String t=sb.toString();
            if(s.equals(t)){
               return true;
            }
        }
       
        return false;
    }
}