class Solution {
    public String replaceDigits(String s) {
        StringBuilder s1=new StringBuilder();
        int j=0;
        int i=1;
        // for(int i=1;i<s.length();i=i+2){
        while(j<s.length() && i<s.length()){    
            s1.append(s.charAt(j));
            int a=(int)s.charAt(j);
            int n=(int)s.charAt(i);
            char ch=(char)(a+n-48);
            s1.append(ch);    
            j+=2;
            i+=2;
        }
        if(s.length()%2!=0){
            s1.append(s.charAt(s.length()-1));
        }
        return s1.toString();
    } 
}