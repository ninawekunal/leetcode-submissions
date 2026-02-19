class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length < 2) return 0;
        
        /**
            Trying the stack implementation. Why? 
            Bc - stack stores monotonically increasing values. 
            int maxProfit = 0;
            [7] -> we need a num > topStack to pop & compute profit.
            [7, 1] 
            if topStack >= current -> add on stack
            else profitAtIndex = current - stack.top() = 4
            top of the stack will be lowest element
            [7,1,5,3,6,4]
            at index 2, price = 5, profit = 4; stack = [7, 1]
            at index 3, price = 3, profit = 4; stack = [7, 1]
            at index 4, price = 6, profit = 4; stack = [7, 1]
            at index 5, price = 4, profit = 4; stack = [7, 1]
         */
        int smallestSoFar = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - smallestSoFar;
            if (profit > 0) {
                
                maxProfit = Math.max(maxProfit, profit);
            } else {
                // We don't wanna consider it.
                smallestSoFar = prices[i];
            }
        }
        return maxProfit;
    }
}