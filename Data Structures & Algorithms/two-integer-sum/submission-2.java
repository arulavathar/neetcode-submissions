class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> indices= new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            int cur=nums[i];
            int rem=target-cur;
            if(indices.containsKey(rem))
            {
                return new int[]{indices.get(rem),i};
            }
            indices.put(cur,i);
        }
        return new int[]{};
    }
}
