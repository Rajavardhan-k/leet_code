class Solution {
    int[] parent;
    public int[] findRedundantConnection(int[][] edges) {
        parent=new int[edges.length+1];
        for (int i=1;i<parent.length;i++) {
            parent[i]=i;
        }
        for (int[] edge:edges) {
            int x=edge[0];
            int y=edge[1];
            if (find(x)==find(y)) {
                return edge; 
            } else {
                union(x,y);
            }
        }
        return new int[0];
    }
    int find(int x) {
        if (x==parent[x]) return x;
        return parent[x]=find(parent[x]);
    }
    void union(int x,int y) {
        int rootx=find(x);
        int rooty=find(y);
        if (rootx!=rooty) {
            parent[rootx]=y;
        }
    }
}