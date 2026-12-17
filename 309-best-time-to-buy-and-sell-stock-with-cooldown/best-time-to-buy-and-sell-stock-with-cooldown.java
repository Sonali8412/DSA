class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        if (n == 0) {
            return 0;
        }

        // Day 0 initialization:
        // - Buying on day 0 gives profit -prices[0] while holding.
        // - Selling on day 0 isn't possible with a prior buy, so start at 0 (or min value).
        // - Resting on day 0 gives profit 0.
        int hold = -prices[0];
        int sold = 0;
        int rest = 0;

        for (int i = 1; i < n; i++) {
            int prevHold = hold;
            int prevSold = sold;
            int prevRest = rest;

            // Keep holding or buy today using profit from a day with no cooldown restriction
            hold = Math.max(prevHold, prevRest - prices[i]);

            // Sell the share we were holding
            sold = prevHold + prices[i];

            // Stay resting or enter cooldown after selling yesterday
            rest = Math.max(prevRest, prevSold);
        }

        return Math.max(sold, rest);
    }
}