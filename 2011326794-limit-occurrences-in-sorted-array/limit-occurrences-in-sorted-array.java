class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        int idx = 0;
        for (int num: nums){
            if(idx < k || nums[idx-k]!=num){
                nums[idx] = num;
                idx++;
            }
        }
        int[] ans = new int [idx];
        System.arraycopy(nums,0,ans,0,idx);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
