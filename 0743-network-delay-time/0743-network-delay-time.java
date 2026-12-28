
class Solution {

    public int networkDelayTime(int[][] times, int n, int k) {

        // Create adjacency list
        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build graph
        for (int[] time : times) {

            int u = time[0];
            int v = time[1];
            int w = time[2];

            adj.get(u).add(new int[]{v, w});
        }

        // Distance array
        int[] dist = new int[n + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        // Min Heap: {node, distance}
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        dist[k] = 0;

        pq.offer(new int[]{k, 0});

        // Dijkstra
        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int distance = curr[1];

            // Skip outdated entries
            if (distance > dist[node]) {
                continue;
            }

            // Explore neighbours
            for (int[] neighbour : adj.get(node)) {

                int nextNode = neighbour[0];
                int weight = neighbour[1];

                int newDistance = distance + weight;

                if (newDistance < dist[nextNode]) {

                    dist[nextNode] = newDistance;

                    pq.offer(new int[]{nextNode, newDistance});
                }
            }
        }

        // Find maximum shortest distance
        int answer = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            answer = Math.max(answer, dist[i]);
        }

        return answer;
    }
}
