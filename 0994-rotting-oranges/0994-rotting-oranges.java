class Solution {
    public int orangesRotting(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;

        Queue<int[]> que=new LinkedList<>();

        int fresh=0;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1) fresh++;
                else if(grid[i][j]==2){
                    que.offer(new int[]{i,j});
                }
            }
        }

        if(fresh==0) return 0;

        int minutes=0;

        int[] dx={0,0,1,-1};
        int[] dy={1,-1,0,0};

        while(!que.isEmpty()){
            int size=que.size();
            boolean rotten=false;


            for(int i=0;i<size;i++){
                int[] curr=que.poll();

                int x=curr[0];
                int y=curr[1];

                for(int d=0;d<4;d++){
                    int nx=x+dx[d];
                    int ny=y+dy[d];

                    if(nx<0 || ny<0 || nx>=row || ny>=col || grid[nx][ny]!=1)
                    continue;

                    grid[nx][ny]=2;
                    fresh--;

                    que.offer(new int[]{nx,ny});

                    rotten=true;
                } 
            }

            if(rotten){
                minutes++;
            }
        }

        return fresh==0?minutes:-1;
    }
}