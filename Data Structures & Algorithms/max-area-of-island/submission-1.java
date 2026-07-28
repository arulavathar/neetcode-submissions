class Solution {

    class Pair{
        int x,y,s;
        public Pair(int x,int y)
        {
            this.x=x;
            this.y=y;
        }
    }

    public int maxAreaOfIsland(int[][] grid){
        int n=grid.length;
        int m=grid[0].length;
        int [][] vis= new int[n][m];
        int[][] dir= {{-1,0},{1,0},{0,-1},{0,1}};
        int maxarea=0;
        Queue<Pair> q= new LinkedList<>();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j]==1 && vis[i][j]==0)
                {
                    q.add(new Pair(i,j));
                    vis[i][j]=1;
                    int curarea=1;
                    while(!q.isEmpty())
                    {
                        int x=q.peek().x;
                        int y=q.peek().y;
                        q.remove();
                        for(int[] d: dir)
                        {
                            int nx=x+d[0];
                            int ny=y+d[1];
                            if(nx>=0 && ny>=0 && nx<n && ny<m && vis[nx][ny]==0 && grid[nx][ny]==1)
                            {
                                q.add(new Pair(nx,ny));
                                curarea++;
                                vis[nx][ny]=1;
                            }
                        }
                        maxarea=Math.max(maxarea,curarea);
                    }
                }
            }
        }
        return maxarea;
    }
}
