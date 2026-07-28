class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
         List<List<Integer>> adj= new ArrayList<>();
         int[] order=new int[numCourses];
        for(int i=0;i<numCourses;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int j=0;j<prerequisites.length;j++)
        {
            adj.get(prerequisites[j][1]).add(prerequisites[j][0]);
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
        int ind=0;
        while(!q.isEmpty())
        {
            int node=q.poll();
            order[ind++]=node;
            for(int a:adj.get(node))
            {
                indeg[a]--;
                if(indeg[a]==0)
                    q.offer(a);
            }
        }
       if(ind!=numCourses)
       {
            return new int[0];
       }
       return order;
    }
}
