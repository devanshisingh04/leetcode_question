class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;
        boolean[][]visited=new boolean[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                    count++; 
                    Queue<int[]> q = new LinkedList<>();
                    q.add(new int[]{i,j});
                    visited[i][j]=true;
                    while(!q.isEmpty()){
                        int[] cell = q.poll();
                        int row = cell[0];
                        int col = cell[1];
                        if(row >0 && grid[row-1][col]=='1' && !visited[row-1][col]){
                            visited[row-1][col]=true;
                            q.add(new int[]{row-1,col});
                        }
                        if(row<n-1&& grid[row+1][col]=='1' && !visited[row+1][col]){
                            visited[row+1][col]=true;
                            q.add(new int[]{row+1,col});
                        }
                        if(col > 0 && grid[row][col-1]=='1' && !visited[row][col-1]){
                            visited[row][col-1]=true;
                            q.add(new int[]{row,col-1});
                        }
                        if(col < m-1 && grid[row][col+1]=='1' && !visited[row][col+1]){
                            visited[row][col+1]=true;
                            q.add(new int[]{row,col+1});
                        }
                    }                }
            }
        }
        return count;
    }
}