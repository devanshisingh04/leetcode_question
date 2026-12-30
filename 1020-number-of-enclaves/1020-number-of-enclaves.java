class Solution {
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[0][j] == 1) {
                    grid[0][j] = -1;
                    q.add(new int[]{0, j});
                }
                if(grid[n-1][j] == 1) {
                    grid[n-1][j] = -1;
                    q.add(new int[]{n-1, j});
                }
                if(grid[i][0] == 1) {
                    grid[i][0] = -1;
                    q.add(new int[]{i, 0});
                }
                if(grid[i][m-1] == 1) {
                    grid[i][m-1] = -1;
                    q.add(new int[]{i, m-1});
                }
            }
        }
        while(!q.isEmpty()) {
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];

            if(row-1 >= 0 && grid[row-1][col] == 1) {
                grid[row-1][col] = -1;
                q.add(new int[]{row-1, col});
            }

            if(row+1 < n && grid[row+1][col] == 1) {
                grid[row+1][col] = -1;
                q.add(new int[]{row+1, col});
            }

            if(col-1 >= 0 && grid[row][col-1] == 1) {
                grid[row][col-1] = -1;
                q.add(new int[]{row, col-1});
            }

            if(col+1 < m && grid[row][col+1] == 1) {
                grid[row][col+1] = -1;
                q.add(new int[]{row, col+1});
            }
        }
        int count = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(grid[i][j] == 1) {
                    count++;
                }
            }
        }

        return count;
    }
}