class Solution {
    boolean ans = false;
    ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
    boolean[] vis;
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] arr : edges) {
            int u = arr[0];
            int v = arr[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        fun(source, destination);
        return ans;
    }
    void fun(int source, int dest) {
        if (vis[source] || ans) return;
        if (source == dest) {
            ans = true;
            return;
        }        
        vis[source] = true;
        for (int neighbor : adj.get(source)) {
            if (!vis[neighbor]) {
                fun(neighbor, dest);
            }
        }
    }
}
