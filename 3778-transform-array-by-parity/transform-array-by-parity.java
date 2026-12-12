class Solution {
    public int[] transformArray(int[] nums) {
        int j=0;
        int []arr=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                arr[j++]=0;
            }
            
            
            
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==1){ 
                arr[j++]=1;
                }
        }
        
        
        return arr;
    }
}