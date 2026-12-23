class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] inorder = new int[n+1];
        int[] outorder = new int[n+1];

        for(int i=0;i<trust.length;i++){
            inorder[trust[i][1]]++;
            outorder[trust[i][0]]++;
        }

        for(int i=1;i<n+1;i++){
            if(inorder[i]==n-1 && outorder[i]==0)
            return i;
        }
        return -1;
    }
}