class Solution {

    public void dfs(int[][] image, int i, int j, int originalColor, int color) {
        int n = image.length;
        int m = image[0].length;
        image[i][j] = color;
        if (j - 1 >= 0 && image[i][j - 1] == originalColor) { // Left
            dfs(image, i, j - 1, originalColor, color);
        }
        if (j + 1 < m && image[i][j + 1] == originalColor) { // Right
            dfs(image, i, j + 1, originalColor, color);
        }
        if (i - 1 >= 0 && image[i - 1][j] == originalColor) { // Up
            dfs(image, i - 1, j, originalColor, color);
        }
        if (i + 1 < n && image[i + 1][j] == originalColor) {    // Down
            dfs(image, i + 1, j, originalColor, color);
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image.length == 0 || image[0].length == 0) {
            return image;
        }
        int originalColor = image[sr][sc];

        if (originalColor == color) {
            return image;
        }
        dfs(image, sr, sc, originalColor, color);
        return image;
    }
}
