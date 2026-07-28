class Solution {
    public int minCostClimbingStairs(int[] cost) {
        for(int i=cost.length-3;i>=0;i--) //get the element of cost which has two values ahead of it
        {
            cost[i]+=Math.min(cost[i+1], cost[i+2]);
        }
        return Math.min(cost[0],cost[1]);
    }
}
