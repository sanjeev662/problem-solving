class Solution {
    public int numIslands(char[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int countIsland=0;

        boolean[][] visited=new boolean[row+1][col+1];

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(visited[i][j] || grid[i][j]=='0') continue;
                dfs(grid,visited,i,j);
                countIsland++;
            }
        }

        return countIsland;       
    }

    public void dfs(char[][] grid,boolean[][] visited,int i,int j){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || visited[i][j] || grid[i][j]=='0'){
            return;
        }

        visited[i][j]=true;

        dfs(grid,visited,i,j+1);
        dfs(grid,visited,i,j-1);
        dfs(grid,visited,i+1,j);
        dfs(grid,visited,i-1,j);
    }
}