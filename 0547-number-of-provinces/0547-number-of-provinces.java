class Solution {
    void dfs(int[][] isConnected, int u, boolean visited[]){
        visited[u]=true;
        for(int v=0;v<isConnected[0].length;v++){
            if(isConnected[u][v]==1 &&  visited[v]==false){
                dfs(isConnected,v,visited);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean visited[] = new boolean[n];
        int count=0;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(isConnected,i, visited);
                count++;
            }
        } 
        return count;
    }
}