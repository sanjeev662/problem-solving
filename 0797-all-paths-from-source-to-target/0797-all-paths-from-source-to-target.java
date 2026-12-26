class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans=new ArrayList<>();

        int n=graph.length;
        List<Integer> temp=new ArrayList<>(); 

        dfs(ans,temp,graph,0,n-1);
        return ans;
    }

    public void dfs(List<List<Integer>> ans,List<Integer> temp,int[][] graph, int curr,int target){
        temp.add(curr);

        if (curr == target) {
            ans.add(new ArrayList<>(temp));
        }
        else{
            for (int i = 0; i < graph[curr].length; i++) {
                int next = graph[curr][i];
                dfs(ans, temp, graph, next, target);
            }
        }
        temp.remove(temp.size()-1);
    }
}








//for undirected graph

// class Solution {
//     public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
//         List<List<Integer>> ans=new ArrayList<>();

//         int n=graph.length;

//         boolean[] visited=new boolean[n];
//         List<Integer> temp=new ArrayList<>();
    
//         dfs(ans,temp, graph,visited,0,n-1);

//         return ans;
//     }

//     public void dfs(List<List<Integer>> ans,List<Integer> temp,int[][] graph,boolean[] visited,int curr,int target){

//         visited[curr] = true;
//         temp.add(curr);

//         if (curr == target) {
//             ans.add(new ArrayList<>(temp));
//         }
//         else{
//             for (int i = 0; i < graph[curr].length; i++) {
//                 int next = graph[curr][i];
//                 if (!visited[next]) {
//                     dfs(ans, temp, graph, visited, next, target);
//                 }
//             }
//         }

//         temp.remove(temp.size()-1);
//         visited[curr] = false;
//     }
// }