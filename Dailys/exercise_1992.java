class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        java.util.List<int[]> result = new java.util.ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 0) {
                    continue;
                }

                int c2 = c;
                while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                    c2++;
                }

                int r2 = r;
                while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                    r2++;
                }

                result.add(new int[]{r, c, r2, c2});

                for (int i = r; i <= r2; i++) {
                    for (int j = c; j <= c2; j++) {
                        land[i][j] = 0;
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}


public class exercise_1992 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.findFarmland(new int[][] {{1, 0, 0}, {0, 1, 1}, {0, 1, 1}}));
    }
}
