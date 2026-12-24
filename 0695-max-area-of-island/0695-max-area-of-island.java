class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;

        boolean[][] visited=new boolean[row+1][col+1];

        int maxArea=0;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(visited[i][j] || grid[i][j]==0) continue;
                int area=dfs(grid,visited,i,j);
                maxArea=Math.max(maxArea,area);
            }
        }
        return maxArea;
    }

    public int dfs(int[][] grid,boolean[][] visited,int i,int j){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || visited[i][j]) return 0;

        visited[i][j]=true;

        if(grid[i][j]==0) return 0;

        int area=1;

        area+=dfs(grid,visited,i,j+1);
        area+=dfs(grid,visited,i,j-1);
        area+=dfs(grid,visited,i+1,j);
        area+=dfs(grid,visited,i-1,j);

        return area;
    }

}