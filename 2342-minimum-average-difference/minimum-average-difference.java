class Solution {
    public int minimumAverageDifference(int[] nums) {
        long []arr=new long [nums.length];
        long sum=0;
        int n=nums.length;
        for( int i =0;i<n;i++){
            sum+=nums[i];
            arr[i]=sum;
        }

        long arr2[]=new long [nums.length];
        long sum1=0;
       
        
        
        for(int i=n-1;i>=0;i--){
            
            arr2[i]=sum1;
            
            sum1+=nums[i];
            
        }
        
        long min=Long.MAX_VALUE;
        long index=0;
       int c=0;
       int k=nums.length-1;
        for(int i=0;i<nums.length;i++){
            long right=0;
            if(k!=0){
                right=(arr2[i]/k--);
            }
            index=Math.abs(arr[i]/(i+1)-right);
            if(min>index){
                 min=Math.min(min,index);
                 c=i;
            }
           
            
        }
        return  c;
    }
}