class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n=heights.length;
        int m=heights[0].length;

        int[][] dist=new int[n][m];

        for(int i=0;i<n;i++){
            Arrays.fill(dist[i],Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[2]-b[2]);

        pq.offer(new int[]{0,0,0});

        dist[0][0]=0;

        int[] dr={-1,1,0,0};
        int[] dc={0,0,-1,1};

        while(!pq.isEmpty()){
            int[] curr=pq.poll();

            int row=curr[0];
            int col=curr[1];
            int effort=curr[2];

            if(row==n-1 && col==m-1){
                return effort;
            }

            for(int i=0;i<4;i++){
                int nr=row+dr[i];
                int nc=col+dc[i];

                if(nr<0 || nc<0 ||nr>=n || nc>=m) continue;

                int diff=Math.abs(heights[row][col]-heights[nr][nc]);

                int newEffort=Math.max(effort,diff);

                if(newEffort<dist[nr][nc]){
                    dist[nr][nc]=newEffort;

                    pq.offer(new int[]{nr,nc,newEffort});
                }
            }
        }
        return 0;
    }
}