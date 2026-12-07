class Solution {
    public String removeOccurrences(String s, String part) {
        
        StringBuilder s2=new StringBuilder(s);
        int i;
        while((i=s2.indexOf(part))!=-1 ) { 
            s2.delete(i,i+part.length());
             }
        
            
        return s2.toString();

        
        
        
    }
}