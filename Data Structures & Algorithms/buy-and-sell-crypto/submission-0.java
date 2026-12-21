class Solution {
    public int maxProfit(int[] prices) {
        int s = 0;
        int l = s+1;
        int p = 0;
        for(int i = 0;i<prices.length;i++){
            for( int j = i+1 ;j<prices.length;j++){
                int currP = prices[j]-prices[i];
                p = Math.max(p,currP); 
            }
        }
        return p;
    }
}
