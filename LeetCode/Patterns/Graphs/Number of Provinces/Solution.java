class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for (int i=0;i<isConnected.length;i++) {
            ArrayList<Integer> al=new ArrayList<>();
            for (int j=0;j<isConnected[0].length;j++) {
                if (isConnected[i][j]==1&&i!=j) {
                    al.add(j);
                }
            }
            ans.add(al);
        }
        int c=0;
        ArrayList<Integer> al1=new ArrayList<>();
        boolean vis[]=new boolean[ans.size()];
        
        for (int i=0;i<ans.size();i++) {
            if (vis[i]==false) {
                c++;
                dfs(i,ans,vis,al1);
            }
        }
        return c;
    }
    void dfs(int node, ArrayList<ArrayList<Integer>> ans, boolean[] vis, ArrayList<Integer> al1) {
        if (vis[node]) return;
        vis[node]=true;
        al1.add(node);
        for (int i:ans.get(node)) {
            if (!vis[i]) dfs(i,ans,vis,al1);
        }
    }
}