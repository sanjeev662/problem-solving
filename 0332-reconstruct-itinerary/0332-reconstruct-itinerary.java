class Solution {

    Map<String, PriorityQueue<String>> adj = new HashMap<>();

    List<String> result = new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {

        // Build adjacency list
        for (List<String> ticket : tickets) {

            String from = ticket.get(0);
            String to = ticket.get(1);

            adj.putIfAbsent(from, new PriorityQueue<>());

            adj.get(from).offer(to);
        }

        // Start DFS from JFK
        dfs("JFK");

        // Reverse result
        Collections.reverse(result);

        return result;
    }

    private void dfs(String airport) {

        PriorityQueue<String> destinations = adj.get(airport);

        while (destinations != null && !destinations.isEmpty()) {

            String next = destinations.poll();

            dfs(next);
        }

        // Add airport after exploring all outgoing edges
        result.add(airport);
    }
}