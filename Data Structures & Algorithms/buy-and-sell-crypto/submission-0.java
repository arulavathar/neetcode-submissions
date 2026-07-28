class Solution {
    public int maxProfit(int[] prices) {
        int minprice=Integer.MAX_VALUE;
        int maxp=0;
        for(int price:prices)
        {
            minprice=Math.min(minprice,price);
            maxp=Math.max(maxp,price-minprice);
        }
        return maxp;
    }
}
