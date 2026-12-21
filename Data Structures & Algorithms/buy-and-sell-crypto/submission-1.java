// class Solution {
//     public int maxProfit(int[] prices) {
//         int s = 0;
//         int l = s+1;
//         int p = 0;
//         for(int i = 0;i<prices.length;i++){
//             for( int j = i+1 ;j<prices.length;j++){
//                 int currP = prices[j]-prices[i];
//                 p = Math.max(p,currP); 
//             }
//         }
//         return p;
//     }
// }
class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int buyPrice = prices[0];

        for(int i = 1; i<prices.length;i++){
            //profit
            if(buyPrice<prices[i]){
                int currP = prices[i]-buyPrice;
                profit = Math.max(profit,currP);
            }
            else{
                buyPrice = prices[i];
            }
            
        }
    return profit;

    }
}
