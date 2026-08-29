class Solution {
    public int help(int i,int j,List<List<Integer>> triangle,int[][]dp,int n){
        if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];

        if(i==n-1) return triangle.get(i).get(j);
        int down=triangle.get(i).get(j)+help(i+1,j,triangle,dp,n);
        int dia=triangle.get(i).get(j)+help(i+1,j+1,triangle,dp,n);

        return dp[i][j]=Math.min(down,dia);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();
        int[][]dp=new int[n][n];

        for(int[] i:dp)
           Arrays.fill(i,Integer.MAX_VALUE);

        return help(0,0,triangle,dp,n);
            }
}