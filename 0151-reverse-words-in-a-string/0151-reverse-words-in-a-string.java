class Solution {
    public String reverseWords(String s) {
        String[] words=s.trim().split("\\s+");
        StringBuilder st=new StringBuilder();
        if(s==null || s.isBlank()){
            return "";
        }
        for(int i=0;i<words.length;i++){
            st.append(words[words.length-i-1]);
            st.append(" ");
        }
        return st.toString().trim();


    }
}