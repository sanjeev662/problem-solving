class Solution {

    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        boolean[] visited = new boolean[n];

        int[] minDist = new int[n];

        Arrays.fill(minDist, Integer.MAX_VALUE);

        minDist[0] = 0;

        int totalCost = 0;

        // Select n points
        for (int i = 0; i < n; i++) {

            int minCost = Integer.MAX_VALUE;
            int minIndex = -1;

            // Find unvisited point with minimum distance
            for (int j = 0; j < n; j++) {

                if (!visited[j] && minDist[j] < minCost) {

                    minCost = minDist[j];
                    minIndex = j;
                }
            }

            // Include selected point in MST
            visited[minIndex] = true;

            totalCost += minCost;

            // Update distances of remaining points
            for (int j = 0; j < n; j++) {

                if (!visited[j]) {

                    int distance = Math.abs(
                        points[minIndex][0] - points[j][0]
                    ) + Math.abs(
                        points[minIndex][1] - points[j][1]
                    );

                    minDist[j] = Math.min(minDist[j], distance);
                }
            }
        }

        return totalCost;
    }
}