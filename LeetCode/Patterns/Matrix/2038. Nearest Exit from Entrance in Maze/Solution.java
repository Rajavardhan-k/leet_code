class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length;
        int n = maze[0].length;
        boolean[][] vis = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        vis[entrance[0]][entrance[1]] = true;
        q.add(new int[]{entrance[0], entrance[1]});
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int steps = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            steps++;
            for (int i = 0; i < size; i++) {
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                for (int[] d : dirs) {
                    int nr = r + d[0];
                    int nc = c + d[1];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n
                            && !vis[nr][nc] && maze[nr][nc] == '.') {
                        if (nr == 0 || nr == m - 1 || nc == 0 || nc == n - 1) {
                            return steps;
                        }
                        vis[nr][nc] = true;
                        q.add(new int[]{nr, nc});
                    }
                }
            }
        }
        return -1;
    }
}