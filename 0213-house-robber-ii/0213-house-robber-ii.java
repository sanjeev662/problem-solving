class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        int[] dp1=new int[n+1];
        Arrays.fill(dp1,-1);
        int[] dp2=new int[n+1];
        Arrays.fill(dp2,-1);
        
        return Math.max(solve(dp1,nums,0,n-2),solve(dp2,nums,1,n-1));
    }

    public int solve(int[] dp,int[] nums,int ind, int end){
        if(ind>end) return 0;
        if(dp[ind]!=-1) return dp[ind];
 
        int skip=solve(dp,nums,ind+1,end);
        int pick=nums[ind]+solve(dp,nums,ind+2,end);

        return dp[ind]=Math.max(skip,pick);
    }
}