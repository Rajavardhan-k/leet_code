import java.util.ArrayList;
import java.util.List;

class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int source = 0;
        int destination = graph.length - 1;
        int n = graph.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph[i].length; j++) {
                adj.get(i).add(graph[i][j]);
            }
        }
        ArrayList<Integer> currentPath = new ArrayList<>();
        currentPath.add(source);
        dfs(source, destination, adj, currentPath);
        return ans;
    }
    private void dfs(int curr, int dest, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> path) {
        if (curr == dest) {
            ans.add(new ArrayList<>(path));
            return;
        }
        for (int neighbor : adj.get(curr)) {
            path.add(neighbor);
            dfs(neighbor, dest, adj, path);
            path.remove(path.size() - 1);
        }
    }
}