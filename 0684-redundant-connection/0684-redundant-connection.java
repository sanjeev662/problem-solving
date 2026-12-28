
class Solution {

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        List<List<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Process edges one by one
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            boolean[] visited = new boolean[n + 1];

            // Check if u and v are already connected
            if (dfs(u, v, adj, visited)) {
                return edge;
            }

            // Add edge in both directions
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return new int[0];
    }

    public boolean dfs(
        int node,
        int destination,
        List<List<Integer>> adj,
        boolean[] visited
    ) {

        if (node == destination) {
            return true;
        }

        visited[node] = true;

        for (int neighbour : adj.get(node)) {

            if (!visited[neighbour]) {

                if (dfs(neighbour, destination, adj, visited)) {
                    return true;
                }
            }
        }

        return false;
    }
}
