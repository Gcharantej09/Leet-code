class Solution {
    public String reverseOnlyLetters(String s) {
        StringBuilder s1=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isLetter(s.charAt(i))){
                s1.append(s.charAt(i));
            }
            
        }
        s1.reverse();
        StringBuilder ans=new StringBuilder();
        int j=0;
        for( int i=0;i<s.length();i++){
           if(Character.isLetter(s.charAt(i))){
            ans.append(s1.charAt(j));
            j++;
           }
           else{
            ans.append(s.charAt(i));
           }
        }
        return ans.toString();
    }
}