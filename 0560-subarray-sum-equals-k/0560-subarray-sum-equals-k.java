class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> mp=new HashMap<>();

        mp.put(0,1);

        int sum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];

            int required=sum-k;

            count+=mp.getOrDefault(required,0);
            mp.put(sum,mp.getOrDefault(sum,0)+1);
        }
        return count;
    }
}