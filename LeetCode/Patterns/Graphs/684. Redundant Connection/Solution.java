class Solution {
    int[] parent;
    public int[] findRedundantConnection(int[][] edges) {
        parent=new int[edges.length+1];
        int ans=-1;
        for (int i=1;i<parent.length;i++) {
            parent[i]=i;
        }
        for (int i=0;i<edges.length;i++) {
            int x=edges[i][0];
            int y=edges[i][1];
            int rootx=find(x);
            int rooty=find(y);
            if(rootx!=rooty){
                parent[rootx]=y;
            }
            else{
                ans=i;
            }
        }
        return edges[ans];
    }
    int find(int x) {
        if (x==parent[x]) return x;
        return parent[x]=find(parent[x]);
    }
}