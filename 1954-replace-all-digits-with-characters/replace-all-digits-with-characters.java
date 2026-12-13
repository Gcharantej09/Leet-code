class Solution {
    public String replaceDigits(String s) {
        char[] t = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            if(!Character.isLetter(s.charAt(i))){
                t[i]=(char)(t[i-1]+(s.charAt(i)-'0'));
            }
            else{
                t[i]=s.charAt(i);
            }
        }
        return new String(t);
    }
}