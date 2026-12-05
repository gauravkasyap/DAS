class Solution {
    public String resultingString(String s) {
       StringBuilder st = new StringBuilder();
       for(char c: s.toCharArray()){
        if(st.length()>0){
            char ts = st.charAt(st.length()-1);

            int n = Math.abs(ts-c);
            if(n==1||n==25){
                st.deleteCharAt(st.length()-1);
                continue;
            }
        }
        st.append(c);
       }

       return st.toString();
    }
}