class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1,r=max(piles);
        int ans=r;
        while(l<=r)
        {
            int m=l+(r-l)/2;
            long t=0;
            for(int i:piles)
            {
                t+=Math.ceil((double) i/m);
            }
            if(t<=h){
                ans=m;
                r=m-1;
            }
            else
                l=m+1;
        }
        return ans;
    }

    public int max(int[] piles)
    {
        int m=0;
        for(int i:piles)
        {
            m=Math.max(i,m);
        }
        return m;
    }
}