class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());

        }

        for(int edge[]:edges){
            int u=edge[0];
            int v=edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean visited[]=new boolean [n];
        return dfs(adj,source,destination,visited); 
    }
    public boolean dfs (ArrayList<ArrayList<Integer>>adj,int start,int des,boolean visited[]){
        if(start==des){
            return true;
        }
        visited[start]=true;

        for(int nbr:adj.get(start)){
            if(!visited[nbr]){
                if(dfs(adj,nbr,des,visited)){
                    return true;
                };
            }
        }
        return false;
    }
}