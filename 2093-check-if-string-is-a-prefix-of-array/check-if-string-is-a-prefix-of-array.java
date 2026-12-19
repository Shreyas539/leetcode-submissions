class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        int k=0;
        StringBuilder sb = new StringBuilder();
        for(String w:words){
            sb.append(w);
            if(k>words.length){
                return false;
            }
            if(s.equals(sb.toString())){
                return true;
            }
            k++;
        }
        return false;
    }
}