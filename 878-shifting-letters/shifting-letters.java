class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char [] ch=s.toCharArray();
     
        int []arr=new int[s.length()];
        int sum=0;
        for( int i=shifts.length-1;i>=0;i--){
            sum=(sum+(shifts[i]%26)%26);
            arr[i]=sum;
        }
        for(int i=0;i<ch.length;i++){
            ch[i]=(char)('a'+((ch[i]-'a')+(arr[i]))%26);
        }
    
    return new String(ch);
    }
}