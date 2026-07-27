class Solution {
    public int maxProduct(int[] nums) {
       int smax=Integer.MIN_VALUE;
       int max=Integer.MIN_VALUE;

       for(int i=0;i<nums.length;i++){
        if(max<nums[i]){
            smax=max;
            max=nums[i];
        }else if(nums[i]>smax){
            smax=nums[i];
        }
       }
       return (max-1)*(smax-1);
    }
}