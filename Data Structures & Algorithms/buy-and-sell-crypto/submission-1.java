class Solution {
    public int maxProfit(int[] prices) {
        //assume first day minprize to buy
        int minprize = prices[0];
        int max_profit=0;
        for(int i=1 ; i<prices.length ; i++){
            int profit= prices[i]- minprize;
            max_profit = Math.max(max_profit , profit);
            minprize = Math.min( minprize , prices[i]);
        }
        return max_profit;
        
    }
}
