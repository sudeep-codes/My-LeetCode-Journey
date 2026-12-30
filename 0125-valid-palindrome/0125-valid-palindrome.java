class Solution {
    public boolean isPalindrome(String s) {
        if(s.length()==0){
            return true;
        }
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(Character.isLetter(ch)){
                sb.append(Character.toLowerCase(ch));
            }
            else if(Character.isDigit(ch)){
                sb.append(ch);
            }
        }
        return (sb.toString()).equals(sb.reverse().toString());
    }
}