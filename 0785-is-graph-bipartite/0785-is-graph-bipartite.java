class Solution {
    boolean bfs(int[][] graph,int curr,int[]color, int currColor){
        color[curr]=currColor;
        Queue<Integer>q= new LinkedList<>();
        q.offer(curr);

        while(!q.isEmpty()){
            int u = q.poll();
            for(int v: graph[u]){
                if(color[v]==color[u]){
                    return false;
                }else if(color[v]==-1){
                    color[v]=1-color[u];
                    q.offer(v);
                }
            }
        }
        return true;
    }
    
    public boolean isBipartite(int[][] graph) {
        int n =graph.length;
        int []color = new int[n];
        Arrays.fill(color,-1);

        for(int i =0;i<n;i++){
            if(color[i]==-1){
                if(bfs(graph,i,color,1)==false){
                    return false;
                }
            }
        }
        return true;
        
    }
}