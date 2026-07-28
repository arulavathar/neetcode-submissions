class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> mpp= new HashMap<>();
        int l=0,ans=0;
        for(int r=0;r<s.length();r++)
        {
            if(mpp.containsKey(s.charAt(r)))
            {
                l=Math.max(mpp.get(s.charAt(r))+1,l);
            }
            mpp.put(s.charAt(r),r);
            ans=Math.max(ans,r-l+1);
        }
        return ans;
    }
}
