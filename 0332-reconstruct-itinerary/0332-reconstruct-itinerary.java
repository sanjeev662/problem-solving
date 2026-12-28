class Solution {

    Map<String, PriorityQueue<String>> adj = new HashMap<>();

    List<String> result = new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {

        // Build adjacency list
        for (int i = 0; i < tickets.size(); i++) {

            String from = tickets.get(i).get(0);
            String to = tickets.get(i).get(1);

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