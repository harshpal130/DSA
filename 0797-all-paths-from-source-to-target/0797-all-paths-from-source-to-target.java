class Solution {
    void dfs(int[][] graph, int u,List<List<Integer>>result,List<Integer> temp,int target){
        temp.add(u);
        if(u==target){
            result.add(new ArrayList<>(temp));
        }
        else{
            for(int v:graph[u]){
                dfs(graph,v,result,temp,target);
            }
            

        }
        temp.remove(temp.size()-1);
        
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>>result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        int n = graph.length;
        int target = n-1;
        dfs(graph,0,result,temp,target);

        return result;
    }
}