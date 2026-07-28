class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numset=new HashSet<>();
        for(int num:nums){
            numset.add(num);
        }
        int longest=0;
        for(int num:nums)
        {
            if(!numset.contains(num-1))
            {
                int len=1;
                while(numset.contains(num+len))
                {
                    len++;
                }
                longest=Math.max(longest,len);
            }
        }
        return longest;
    }
}
