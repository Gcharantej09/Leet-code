class Solution {
    public int countPrefixes(String[] words, String s) {
        List<String>s2=new ArrayList<>();
        for( int i=0;i<s.length();i++){
            s2.add(s.substring(0,i+1));
        }
        int j=0;
        int c=0;
        for(int i=0;i<words.length;i++){
            if(s2.contains(words[i])){
                c++;
             
            }
        }
        return c;
    }
}