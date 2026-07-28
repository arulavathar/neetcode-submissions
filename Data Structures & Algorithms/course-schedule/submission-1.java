class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj= new ArrayList<>();
        Stack <Integer> st= new Stack<>();
        for(int i=0;i<numCourses;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int j=0;j<prerequisites.length;j++)
        {
            adj.get(prerequisites[j][0]).add(prerequisites[j][1]);
        }
        int [] indeg= new int[numCourses];
        for(int i=0;i<numCourses;i++)
        {
            for(int req:adj.get(i))
            {
                indeg[req]++;
            }
        }
        Queue<Integer> q= new LinkedList<>();
        for(int i=0;i<numCourses;i++)
        {
            if(indeg[i]==0)
                q.add(i);
        }
        while(!q.isEmpty())
        {
            int node=q.poll();
            st.add(node);
            for(int a:adj.get(node))
            {
                indeg[a]--;
                if(indeg[a]==0)
                    q.offer(a);
            }
        }
        return st.size()==numCourses?true:false;
    }
}
