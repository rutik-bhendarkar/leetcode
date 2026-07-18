class Solution {
    public int findGCD(int[] nums) {
      int min=Integer.MAX_VALUE;
      int max=Integer.MIN_VALUE;

      for(int i=0;i<nums.length;i++){
        if(min>nums[i])min=nums[i];
        if(max<nums[i])max=nums[i];
      }  
     
      for(int i=min;i>0;i--){
        if(min%i==0 && max%i==0){
       return i;
        }
      }
      return 1;
    }
}