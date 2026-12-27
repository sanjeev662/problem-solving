class Solution {

    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries
    ) {

        List<List<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // Build graph
        for (int[] pre : prerequisites) {
            adj.get(pre[0]).add(pre[1]);
        }

        List<Boolean> result = new ArrayList<>();

        // Process every query
        for (int[] query : queries) {

            int source = query[0];
            int destination = query[1];

            boolean[] visited = new boolean[numCourses];

            result.add(dfs(source, destination, adj, visited));
        }

        return result;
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
