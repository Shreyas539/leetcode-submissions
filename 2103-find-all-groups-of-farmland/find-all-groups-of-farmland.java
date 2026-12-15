class Solution {
    int[][] dir = {{-1,0},{0,-1},{1,0},{0,1}};

    public int[][] findFarmland(int[][] land) {
        List<int[]> ans = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    int[] bottomRight = new int[]{i,j};
                    dfs(land,i,j,m,n,bottomRight);
                    ans.add(new int[]{i,j,bottomRight[0],bottomRight[1]});
                }
            }
        }

        int[][] res = new int[ans.size()][4];
        for(int i=0;i<ans.size();i++){
            res[i] = ans.get(i);
        }
        return res;
    }
    private void dfs(int[][] land,int row,int col,int m,int n,int[] bottomRight){
        if(land[row][col]==0){
            return;
        }

        land[row][col]=0;
        bottomRight[0] = Math.max(row,bottomRight[0]);
        bottomRight[1] = Math.max(col,bottomRight[1]);

        for(int[] d:dir){
            int nr= row+d[0];
            int nc = col+d[1];

            if(nr<0 || nc<0 || nr>=m || nc>=n || land[nr][nc]==0){
                continue;
            }

            dfs(land,nr,nc,m,n,bottomRight);
        }
    }
}