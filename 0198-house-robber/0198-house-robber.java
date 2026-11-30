class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        
        return solve(dp,nums,0);
    }

    public int solve(int[] dp,int[] nums,int ind){
        if(ind>=nums.length) return 0;
        if(dp[ind]!=-1) return dp[ind];

        int skip=solve(dp,nums,ind+1);
        int pick=nums[ind]+solve(dp,nums,ind+2);

        return dp[ind]=Math.max(skip,pick);
    }
}