
class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        int time = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(grid[i][j] == 1){
                    fresh++;
                }
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
            }
        }
        while(!q.isEmpty() && fresh > 0){

            int size = q.size();

            for(int k = 0; k < size; k++){

                int[] cell = q.poll();

                int row = cell[0];
                int colm = cell[1];
                if(row > 0 && grid[row-1][colm] == 1){
                    grid[row-1][colm] = 2;
                    fresh--;
                    q.add(new int[]{row-1,colm});
                }
                if(row < n-1 && grid[row+1][colm] == 1){
                    grid[row+1][colm] = 2;
                    fresh--;
                    q.add(new int[]{row+1,colm});
                }
                if(colm > 0 && grid[row][colm-1] == 1){
                    grid[row][colm-1] = 2;
                    fresh--;
                    q.add(new int[]{row,colm-1});
                }
                if(colm < m-1 && grid[row][colm+1] == 1){
                    grid[row][colm+1] = 2;
                    fresh--;
                    q.add(new int[]{row,colm+1});
                }
            }

            time++;
        }

        if(fresh > 0){
            return -1;
        }

        return time;
    }
}
