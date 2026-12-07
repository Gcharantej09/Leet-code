class Solution {
    public String removeOccurrences(String s, String part) {
        
        StringBuilder s2=new StringBuilder();
        for( int i=0;i<s.length();i++){
            s2.append(s.charAt(i));
            if(s2.length()>=part.length()){
                int j=s2.indexOf(part);
                if(j!=-1){

                    //delete function here
                    s2.delete(j,j+part.length());
                }
            }
        }
        
        return s2.toString();
    }
}