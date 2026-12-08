class Solution {
    public int waysToSplitArray(int[] nums) {
     
        long sum=0;
        for(long i:nums){
            sum+=i;
            
        }
        
        long ans=0;
        long leftsum=0;
        int c=0;
        for(int i=0;i<nums.length-1;i++){
            leftsum+=nums[i];
            ans=sum-leftsum;
            if(ans<=leftsum){
                c++;
            }
        }
        return c--;
    }
}