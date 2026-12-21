class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        for (int start = 0; start < n; start++) {
            if (color[start] != 0) continue;
            Queue<Integer> queue = new LinkedList<>();
            color[start] = 1;
            queue.offer(start);
            while (!queue.isEmpty()) {
                int curr = queue.poll();
                for (int next : graph[curr]) {
                    if (color[next] == 0) {
                        color[next] = -color[curr];
                        queue.offer(next);
                    } else if (color[next] == color[curr]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
