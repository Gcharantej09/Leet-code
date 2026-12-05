class Solution {
    public int maximumPossibleSize(int[] nums) {
        int ans=0;
        int c=0;
        for(int i:nums){
            if(ans<=i){
                c++;
                ans=i;
            }
        }
        return c;
    }
}