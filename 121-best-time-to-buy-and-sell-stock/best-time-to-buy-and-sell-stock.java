class Solution {
    public int maxProfit(int[] prices) {
        int currentProfit=0,maxProfit=0;
        int minBuyPrice=prices[0];
        for(var price:prices){
            if(price<minBuyPrice){
                minBuyPrice=price;
            }
            else{
                currentProfit=price-minBuyPrice;
                maxProfit=Math.max(maxProfit,currentProfit);
            }
        }
        return maxProfit;
    }
}