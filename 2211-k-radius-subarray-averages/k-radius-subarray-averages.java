class Solution {
    public int[] getAverages(int[] nums, int k) {

        int arr[]=new int[nums.length];
        for( int i=0;i<nums.length;i++){
            arr[i]=-1;
        }
        long sum=0;
        int l=0;
        int m=k;
        int n=k+k;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(i==n){
                arr[m]=(int)(sum/(2L*k+1));
                sum-=nums[l];
                l++;
                m++;n++;
            }
        }
        return arr;
    }
}