class Solution {
    public int maxProfit(int[] prices) {
        //two pointer??
        int left = 0;
        int right = 1; //potential selling day
        int profit =0;
        while(right<prices.length){
            if(prices[right]<prices[left]){
                left=right; //move
            } else{
                profit=Math.max(profit, prices[right]-prices[left]);
            }
            right++;
        }
        return profit;
    }
}
