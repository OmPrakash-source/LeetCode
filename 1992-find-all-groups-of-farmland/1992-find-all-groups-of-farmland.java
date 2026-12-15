class Solution {
    public int[][] findFarmland(int[][] grid) {
        
        List<int[]>result = new ArrayList<>();

        int n = grid.length;
        int m = grid[0].length;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 1){
                    int r = i;
                    int c = j;
                    while(r+1 < n && grid[r+1][c] == 1) r++;
                    while(c+1 < m && grid[r][c+1] == 1) c++;
                    for(int x=i; x<=r; x++){
                        for(int y=j; y<=c; y++){
                            grid[x][y] = 0;
                        }
                    }
                    result.add(new int[]{i, j, r, c});
                }
            }
        }
    return result.toArray(new int[result.size()][]);
    }
}