class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str= new StringBuilder(); 
        for(String dt:words){
            str.append(dt);

            if(Objects.equals(s,str.toString())) return true;
        }

        return false;
    }
}