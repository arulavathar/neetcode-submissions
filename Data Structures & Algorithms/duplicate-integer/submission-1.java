class Solution {
    public boolean hasDuplicate(int[] nums) {
       Set<Integer> num= new HashSet<>();
       for(int i: nums)
       {
            if(num.contains(i))
            {
                return true;
            }
            num.add(i);
       }
       return false;
    }
}