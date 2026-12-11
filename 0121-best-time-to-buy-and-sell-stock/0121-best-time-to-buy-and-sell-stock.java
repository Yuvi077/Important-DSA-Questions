class Solution {
    public int maxProfit(int[] prices) {
        int minprice=Integer.MAX_VALUE;
        int maxprice=0;
        for(int i=0;i<prices.length;i++){
            int currprice=prices[i];
            if(currprice<minprice){
                minprice=currprice;
            }
            else if(currprice-minprice>maxprice){
                maxprice=currprice-minprice;
            }
        }
        return maxprice;
    }
}