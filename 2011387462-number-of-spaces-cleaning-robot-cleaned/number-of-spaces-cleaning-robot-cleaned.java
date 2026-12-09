class Solution {
    public int numberOfCleanRooms(int[][] room) {
        int m = room.length, n = room[0].length;
        
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        int r = 0, c = 0, d = 0;
        int cleanCount = 0;
        int[][] seen = new int[m][n];

        while ((seen[r][c] & (1 << d)) == 0) {
            if (seen[r][c] == 0) cleanCount++;   
            seen[r][c] |= (1 << d);          

            int nr = r + dirs[d][0], nc = c + dirs[d][1];
            if (nr >= 0 && nr < m && nc >= 0 && nc < n && room[nr][nc] == 0) {
                r = nr;
                c = nc;
            } else {
                d = (d + 1) % 4;                 
            }
        }
        return cleanCount;
    }
}
