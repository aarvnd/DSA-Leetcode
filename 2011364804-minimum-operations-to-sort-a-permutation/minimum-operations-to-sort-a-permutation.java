class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int s = nums[0];
        boolean isAsc = true, isDesc = true;
        for(int i = 0; i<n; i++){
            if(nums[i] !=((s+i)%n)) isAsc = false;
            if(nums[i] !=(((s-i)%n)+n)%n) isDesc = false;
        }
        int best = Integer.MAX_VALUE;
        if(isAsc){
            best = Math.min(best, Math.min((n-s)%n, 2+Math.min(s,n-s)));
        }
        if(isDesc){
            best = Math.min(best, 1+ Math.min((s+1)%n,(n-s-1)%n));
        }
        return best == Integer.MAX_VALUE ?-1 : best;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
