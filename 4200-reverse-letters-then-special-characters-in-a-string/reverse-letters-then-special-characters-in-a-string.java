class Solution {
    public String reverseByType(String s) {
        StringBuilder s1=new StringBuilder();
        StringBuilder s2=new StringBuilder();
        for( int i=0;i<s.length();i++){
            if(s.charAt(i)>96&&s.charAt(i)<123){
                s1.append(s.charAt(i));
            }
            else{
                s2.append(s.charAt(i));
            }
        }
        s1.reverse();
        
        
            s2.reverse();
            
        
        StringBuilder ans=new StringBuilder();
        int j=0;
        
        int k=0;
             for(int i=0;i<s.length();i++){
            if( !Character.isLetter(s.charAt(i))){
                ans.append(s2.charAt(j));
                j++;
                
            }
            else{

                    ans.append(s1.charAt(k));
                
                k++;
                
               
            }
        }
        return ans.toString();
    }
}