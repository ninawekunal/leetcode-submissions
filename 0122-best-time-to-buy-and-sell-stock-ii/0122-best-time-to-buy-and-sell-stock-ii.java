class Solution {
    public int maxProfit(int[] prices) {
        // prices = [7,1,5,3,6,4]
        
        // Time: O(n), Space: O(1)
        if(prices.length < 2){
            return 0;
        }
        
        int totalProfit = 0;
        for(int i = 0; i < prices.length - 1; i++){
            if(prices[i] < prices[i + 1]){
                int profit = prices[i + 1] - prices[i];
                totalProfit += profit;
            }
        }
        
        return totalProfit;
    }
}