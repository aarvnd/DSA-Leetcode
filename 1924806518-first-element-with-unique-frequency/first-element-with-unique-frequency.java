import java.util.*;

class Solution {
    public int firstUniqueFreq(int[] nums) {
        int[] minaveloru = nums.clone();
        
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }
        
        Map<Integer, Integer> freqCount = new HashMap<>();
        for (int f : freq.values()) {
            freqCount.put(f, freqCount.getOrDefault(f, 0) + 1);
        }
        
        for (int n : nums) {
            if (freqCount.get(freq.get(n)) == 1) {
                return n;
            }
        }
        
        return -1;
    }
}
