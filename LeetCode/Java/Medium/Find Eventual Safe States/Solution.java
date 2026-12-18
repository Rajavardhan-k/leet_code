class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            ans.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                ans.get(graph[i][j]).add(i);
            }
        }
        ArrayList<Integer> adj=new ArrayList<Integer>();
        int in_deg[]=new int[ans.size()];
        for(ArrayList<Integer> al:ans){
            for(int i: al) in_deg[i]++;
        }
        Queue<Integer> q= new LinkedList<>();
         for(int i=0;i<ans.size();i++){
            if(in_deg[i]==0) q.add(i);
        }
        while(! q.isEmpty()){
            int node=q.poll();
            adj.add(node);
            for(int i:ans.get(node)){
                in_deg[i]--;
                if(in_deg[i]==0) q.add(i);
            }
        }
        Collections.sort(adj);
        return adj;
    }
}