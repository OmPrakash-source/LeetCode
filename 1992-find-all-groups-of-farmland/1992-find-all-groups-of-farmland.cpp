class Solution {
public:
    int delr[4] = {0, 1, 0, -1};
    int delc[4] = {1, 0, -1, 0};
    int n;
    int m;
    void dfs(int r, int c, int &mr, int &mc, vector<vector<int>>& grid){
        grid[r][c] = 0;
        mr = max(mr, r);
        mc = max(mc, c);
        for(int i=0; i<4; i++){
            int nr = r + delr[i];
            int nc = c + delc[i];
            if(nr >= 0 && nc >= 0 && nr < n && nc < m && grid[nr][nc] == 1){
                dfs(nr, nc, mr, mc, grid);
            }
        }
    }
    vector<vector<int>> findFarmland(vector<vector<int>>& land) {
        n=land.size();
        m=land[0].size();
        vector<vector<int>>res;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(land[i][j] == 1){
                    int mr = i, mc = j;
                    dfs(i, j, mr, mc, land);
                    res.push_back({i, j, mr, mc});
                }
            }
        }
        return res;
    }
};