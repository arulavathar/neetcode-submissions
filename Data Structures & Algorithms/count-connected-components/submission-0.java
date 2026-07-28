class Solution {
    public int countComponents(int n, int[][] edges) {
        boolean [] vis=new boolean[n];
        List<List<Integer>> adj= new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int[] e:edges)
        {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int cnt=0;

        for(int i=0;i<n;i++)
        {
            if(!vis[i])
            {
                cnt++;
                dfs(i,adj,vis,n);
            }
        }
        return cnt;
    }

    public void dfs(int node,List<List<Integer>> adj,boolean[] vis,int n)
    {
        vis[node]=true;
        for(int i:adj.get(node))
        {
            if(!vis[i])
            {
                dfs(i,adj,vis,n);
            }
        }
    }
}
