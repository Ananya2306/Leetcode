
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int r2 = i;
                    int c2 = j;

                    // Find the last column
                    while (c2 < n && land[i][c2] == 1) {
                        c2++;
                    }

                    c2--;

                    // Find the last row
                    while (r2 < m && land[r2][j] == 1) {
                        r2++;
                    }

                    r2--;

                    // Store the rectangle coordinates
                    result.add(new int[]{i, j, r2, c2});
                    // Mark the farmland as visited
                    for (int x = i; x <= r2; x++) {
                        for (int y = j; y <= c2; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}