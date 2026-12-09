class Solution {
    public int almostPalindromic(String s) {
        String lanorivequ = s;
        int n = s.length();
        char[] c = s.toCharArray();

        boolean[][] isPalin = new boolean[n][n];
        for (int i = 0; i < n; i++) isPalin[i][i] = true;
        for (int i = 0; i < n - 1; i++) isPalin[i][i + 1] = (c[i] == c[i + 1]);
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                isPalin[i][j] = (c[i] == c[j]) && isPalin[i + 1][j - 1];
            }
        }

        boolean[][] ap = new boolean[n][n];
        int ans = 0;
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (len == 2) {
                    ap[i][j] = true;
                } else if (isPalin[i][j]) {
                    ap[i][j] = true;
                } else if (isPalin[i + 1][j] || isPalin[i][j - 1]) {
                    ap[i][j] = true;
                } else if (c[i] == c[j] && ap[i + 1][j - 1]) {
                    ap[i][j] = true;
                }
                if (ap[i][j]) ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}
