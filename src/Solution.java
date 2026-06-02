public class Solution {

    public static int maxProfit(int[] prices){
        // set the left pointer and profit to 0;
        int left = 0 , profit = 0;

        // set the pointer one ahead of the left
        for(int right = 1; right < prices.length; right++){

            // if the right value is greater than the left
            // then there's an opportunity for profit
            if(prices[right] > prices[left]){
                // work out the profit that can be made
                int currentProfit = prices[right] - prices[left];
                // then store the maximum value within profit
                profit = Math.max(currentProfit,profit);
            } else {
                // otherwise move the left pointer up by one
                left = right;
            }
        }

        return profit;
    }


    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};

        System.out.println(maxProfit(prices));
    }

}
