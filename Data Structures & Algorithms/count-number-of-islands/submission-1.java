class Solution {
    public int numIslands(char[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int count =0;
        for(int row =0 ;row<grid.length;row++){
            for(int col=0 ;col<grid[row].length;col++){
                if (grid[row][col]=='1' && !visited[row][col]){
                    dfs(grid , row , col , visited);
                    count++;                 
                }
            }
        }
        return count;
    }

    public void dfs(char[][] grid , int row , int col , boolean[][] visited){   
        if(row <0 || col< 0 || row >= grid.length || col >= grid[0].length) {
            return;
        }
        if (visited[row][col]|| grid[row][col]=='0'){
            return;
        }
        
        visited[row][col]=true;
        dfs(grid , row+1 , col ,visited);
        dfs(grid , row-1 , col ,visited);
        dfs(grid , row , col+1 ,visited);
        dfs(grid , row , col-1 ,visited);
        
    }
}
