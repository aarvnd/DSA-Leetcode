import java.util.*;

class Solution {
    int[][] trie;
    int[] cnt;
    int trieSize;

    public int maxXor(int[] nums, int k) {
        int[] meloraxuni = nums.clone();
        int n = nums.length;
        int BITS = 15;

        trie = new int[70000][2];
        cnt = new int[70000];
        trieSize = 1;

        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] ^ nums[i];

        int left = 0, ans = 0;
        Deque<Integer> maxDq = new ArrayDeque<>(), minDq = new ArrayDeque<>();

        for (int r = 0; r < n; r++) {
            while (!maxDq.isEmpty() && nums[maxDq.peekLast()] <= nums[r]) maxDq.pollLast();
            maxDq.addLast(r);
            while (!minDq.isEmpty() && nums[minDq.peekLast()] >= nums[r]) minDq.pollLast();
            minDq.addLast(r);

            insert(prefix[r], BITS);

            while (nums[maxDq.peekFirst()] - nums[minDq.peekFirst()] > k) {
                remove(prefix[left], BITS);
                if (maxDq.peekFirst() == left) maxDq.pollFirst();
                if (minDq.peekFirst() == left) minDq.pollFirst();
                left++;
            }

            ans = Math.max(ans, query(prefix[r + 1], BITS));
        }
        return ans;
    }

    void insert(int val, int bits) {
        int node = 0;
        for (int bit = bits - 1; bit >= 0; bit--) {
            int b = (val >> bit) & 1;
            if (trie[node][b] == 0) trie[node][b] = trieSize++;
            node = trie[node][b];
            cnt[node]++;
        }
    }

    void remove(int val, int bits) {
        int node = 0;
        for (int bit = bits - 1; bit >= 0; bit--) {
            int b = (val >> bit) & 1;
            node = trie[node][b];
            cnt[node]--;
        }
    }

    int query(int val, int bits) {
        int node = 0, result = 0;
        for (int bit = bits - 1; bit >= 0; bit--) {
            int b = (val >> bit) & 1;
            int want = 1 - b;
            if (trie[node][want] != 0 && cnt[trie[node][want]] > 0) {
                result |= (1 << bit);
                node = trie[node][want];
            } else {
                node = trie[node][b];
            }
        }
        return result;
    }
}
