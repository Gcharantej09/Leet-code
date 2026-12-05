class Solution {
    public int numberOfAlternatingGroups(int[] nums) {
        int c=0;
        for(int i=1;i<nums.length-1;i++){
            if(nums[i-1]!=nums[i]&&nums[i]!=nums[i+1]){
                c++;
            }
            
        }
        if(nums[nums.length-1]!=nums[0]&&nums[0]!=nums[1]){
                c++;
            }
            if(nums[nums.length-2]!=nums[nums.length-1]&&nums[nums.length-1]!=nums[0]){
                c++;
            }
        return c;
    }
}