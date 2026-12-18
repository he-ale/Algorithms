public class Solution {
    public int NumIslands(char[][] grid) {
        int islands= 0;
        for (int i = 0; i < grid.Length; i++)
        {
            for (int j = 0; j < grid[0].Length; j++)
            {
                if(grid[i][j] == '1')
                {
                    islands++;
                    bfs(grid, i, j);
                }
            }
        } 
        return islands;
    }

    public void bfs(char[][] grid, int i, int j)
    {
        if (i >= grid.Length || j >= grid[0].Length || i < 0 || j < 0 || grid[i][j] != '1')
        {
            return;
        }        
        grid[i][j]= '0';
        bfs(grid, i+1, j);
        bfs(grid, i-1, j);
        bfs(grid, i, j+1);
        bfs(grid, i, j-1);
    }
}