class Solution {
    public int climbStairs(int n) {
        if(n<=1) return n;
      

      int prev1=2,prev2=1;
      int curr=0;
      for(int i=2;i<n;i++){
       curr=prev1+prev2;
       prev2=prev1;
       prev1=curr;
       
      }
      return prev1;
      }
}