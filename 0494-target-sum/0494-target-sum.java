// class Solution {
//     public int findTargetSumWays(int[] nums, int target) {
//         return solve(nums,0,0,target);
//     }

//     public int solve(int[] nums,int index,int sum,int target){
//         if(index==nums.length)
//         {
//             if(sum==target) return 1;
//             else return 0;
//         }

//         return solve(nums,index+1,sum+nums[index],target) + solve(nums,index+1,sum-nums[index],target);
//     }
// }


class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum=0;
        
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        if(Math.abs(target)>sum) return 0;

        int[][] dp=new int[nums.length][sum*2+1];

        for(int i=0;i<nums.length;i++){
            Arrays.fill(dp[i],-1);
        }


        return solve(nums,0,0,target,sum,dp);
    }

    public int solve(int[] nums,int index,int sum,int target,int offset,int[][] dp){
        if(index==nums.length)
        {
            if(sum==target) return 1;
            else return 0;
        }

        int col=offset+sum;

        if(dp[index][col]!=-1){
            return dp[index][col];
        }

        return dp[index][col]= solve(nums,index+1,sum+nums[index],target,offset,dp) + solve(nums,index+1,sum-nums[index],target,offset,dp);
    }
}