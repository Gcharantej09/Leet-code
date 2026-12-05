class Solution {
    public String resultingString(String s) {
        Stack<Character>s1=new Stack<>();
        for(char c:s.toCharArray()){
            if(s1.isEmpty()){
                s1.push(c);
            }
            else if(Math.abs(s1.peek()-c)==1 || Math.abs(s1.peek()-c)==25){
                s1.pop();
            }
            else{
                s1.push(c);
            }
        }
        StringBuilder s2=new StringBuilder();
        while(!s1.isEmpty()){
            s2.append(s1.pop());
        }
        return s2.reverse().toString();
    }
}