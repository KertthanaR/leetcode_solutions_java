class Solution {
    public int findCircleNum(int[][] g) {
        int n=g.length;
        boolean[] vis=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                count++;
                dfs(i,g,vis);
            }
        }
        return count++;
    }
    private void dfs(int node,int[][] g,boolean[] vis){
        vis[node]=true;
        for(int i=0;i<g.length;i++){
            if(g[node][i]==1&&!vis[i])
            dfs(i,g,vis);

        }
    }
}