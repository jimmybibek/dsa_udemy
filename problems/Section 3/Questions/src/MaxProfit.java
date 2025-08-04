public class MaxProfit {
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};

        maxprofit(prices);
    }

    public static void maxprofit(int[] prices){
        int minsofar = prices[0];
        int ans = 0;
        for(int i =0;i< prices.length;i++){
            int profit =prices[i] - minsofar;
            if(profit>ans){
                ans = profit;
            }
            minsofar = Math.min(minsofar,prices[i]);
        }

        System.out.println(ans);
    }
}
