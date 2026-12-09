import java.util.Arrays;
class Solution {    
    public double minPrice(int[] prices, int[] discounts) {        Arrays.sort(prices);      // ascending  
Arrays.sort(discounts);   // ascending        
int n = prices.length;        
                                                           
int k = discounts.length;       
double total = 0;
int di = k - 1; 
for (int i = n - 1; i >= 0; i--) {
    if (di >= 0) { 
        total += prices[i] * (100.0 - discounts[di]) / 100.0;                
    di--;            } else {                
    
        total += prices[i];              
    }        
}        
                                                           return total;    
                                                          }
}
