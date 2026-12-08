class Solution {
    public int maxProfit(int[] prices) {
        int min=Integer.MAX_VALUE;
        int max=0;
        int s=0;
        for(int i=0;i<prices.length;i++){
            if(min>prices[i]){
                min=prices[i];
                s=i;
            }
        }
        for(int i=s+1;i<prices.length;i++){
            max=Math.max(max,prices[i]-prices[s]);
        }
        return max;
    }
}