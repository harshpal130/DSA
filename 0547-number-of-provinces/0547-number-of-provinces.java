class Solution {
    void dfs(HashMap<Integer, ArrayList<Integer>> adj, boolean visited[],int u){
        visited[u]=true;

        for(int v:adj.get(u)){
            if(visited[v]==false){
                dfs(adj,visited,v);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        HashMap<Integer, ArrayList<Integer>> adj = new HashMap<>();

        for(int i=0;i<n;i++){
            adj.put(i,new ArrayList<>());
        }

        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++){
                if(isConnected[i][j]==1 && i!=j){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        boolean visited[] = new boolean[n];
        int count = 0;

        for(int i=0;i<n;i++){
            if(visited[i]==false){
                count++;
                dfs(adj,visited,i);
            }
        }
        return count;
        
    }
}