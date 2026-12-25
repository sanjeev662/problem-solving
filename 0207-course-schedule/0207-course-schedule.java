
class Solution {

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        List<List<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // Build graph
        for (int[] pre : prerequisites) {

            int course = pre[0];
            int prerequisite = pre[1];

            adj.get(prerequisite).add(course);
        }

        int[] visited = new int[numCourses];

        // Check every course
        for (int i = 0; i < numCourses; i++) {

            if (visited[i] == 0) {

                if (!dfs(i, adj, visited)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean dfs(int node, List<List<Integer>> adj,
                        int[] visited) {

        // Cycle detected
        if (visited[node] == 1) {
            return false;
        }

        // Already processed
        if (visited[node] == 2) {
            return true;
        }

        // Mark as currently visiting
        visited[node] = 1;

        for (int next : adj.get(node)) {

            if (!dfs(next, adj, visited)) {
                return false;
            }
        }

        // Mark as completely processed
        visited[node] = 2;

        return true;
    }
}
