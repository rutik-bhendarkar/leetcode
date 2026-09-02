class Solution {
    public boolean help(int i,int target,int[][]dp,int[]nums){
        if(target==0) return true;
        if(i==0) return nums[i]==target;

        if(dp[i][target]!=-1)return dp[i][target]==1;
        boolean nottaken=help(i-1,target,dp,nums);
        boolean taken=false;

        if(nums[i]<=target){
            taken=help(i-1,target-nums[i],dp,nums);
        } 
        dp[i][target]=(taken||nottaken)?1:0;
        return (taken||nottaken);
    }
    public boolean canPartition(int[] nums) {
     int Tsum=0;
     for(int i=0;i<nums.length;i++){
        Tsum+=nums[i];
     } 
     if(Tsum%2!=0) return false;
     int target=Tsum/2;
     
     int[][]dp=new int[nums.length][target+1];
     for(int[]a:dp){
        Arrays.fill(a,-1);
     }  
     return help(nums.length-1,target,dp,nums);
    }
}