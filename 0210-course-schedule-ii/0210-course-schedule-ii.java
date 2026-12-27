
class Solution {

    public int[] findOrder(int numCourses, int[][] prerequisites) {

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

        Stack<Integer> stack = new Stack<>();

        // DFS for every unvisited node
        for (int i = 0; i < numCourses; i++) {

            if (visited[i] == 0) {

                if (!dfs(i, adj, visited, stack)) {
                    return new int[0];
                }
            }
        }

        // Convert stack into answer
        int[] result = new int[numCourses];

        int index = 0;

        while (!stack.isEmpty()) {
            result[index++] = stack.pop();
        }

        return result;
    }

    public boolean dfs(
        int node,
        List<List<Integer>> adj,
        int[] visited,
        Stack<Integer> stack
    ) {

        // Currently visiting: cycle detected
        if (visited[node] == 1) {
            return false;
        }

        // Already completely processed
        if (visited[node] == 2) {
            return true;
        }

        visited[node] = 1;

        for (int neighbour : adj.get(node)) {

            if (!dfs(neighbour, adj, visited, stack)) {
                return false;
            }
        }

        // Completely processed
        visited[node] = 2;

        stack.push(node);

        return true;
    }
}
