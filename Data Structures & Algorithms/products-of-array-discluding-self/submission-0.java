class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod=1,zerocnt=0;
        for(int n:nums)
        {
            if(n==0) 
               zerocnt++;
            else   
                prod*=n;
        }
        if(zerocnt>1)
            return new int[nums.length];
        
        int ans[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(zerocnt>0)
            {
                ans[i]=(nums[i]==0)?prod:0;
            }
            else
                ans[i]=prod/nums[i];
        }
        return ans;
    }
}  
