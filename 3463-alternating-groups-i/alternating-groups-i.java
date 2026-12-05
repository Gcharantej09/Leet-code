class Solution {
    public int numberOfAlternatingGroups(int[] nums) {
        int c=0;
        for(int i=1;i<nums.length-1;i++){
            if(nums[i-1]!=nums[i]&&nums[i]!=nums[i+1]){
                c++;
            }
            
        }
        int n=nums.length;
        if(nums[n-1]!=nums[0]&&nums[0]!=nums[1]){
                c++;
            }
            if(nums[n-2]!=nums[n-1]&&nums[n-1]!=nums[0]){
                c++;
            }
        return c;
    }
}