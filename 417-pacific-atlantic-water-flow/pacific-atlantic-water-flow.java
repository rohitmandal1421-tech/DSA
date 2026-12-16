class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        List<List<Integer>> result = new ArrayList<>();

        int m = heights.length;
        int n = heights[0].length;

         boolean[][] pacific = new boolean[m][n];
         boolean[][] atlantic = new boolean[m][n];

         for(int i=0; i<m; i++){
            dfs(heights,i,0,pacific,heights[i][0]);
            dfs(heights,i,n-1,atlantic,heights[i][n-1]);
         } 

         for(int j=0; j<n; j++){
            dfs(heights,0,j,pacific,heights[0][j]);
            dfs(heights,m-1,j,atlantic,heights[m-1][j]);
         }
         for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(pacific[i][j] && atlantic[i][j]){
                    result.add(Arrays.asList(i,j));
                }
            }
         }
         return result;
    }
    private void dfs(int[][] heights, int row, int col, boolean[][] visited,
    int prevHeight){
        if(row<0 || row>=heights.length || col<0 || col >= heights[0].length ||
        visited[row][col] || heights[row][col] < prevHeight){
            return;
        }
        visited[row][col] = true;

        dfs(heights,row+1,col,visited,heights[row][col]);
        dfs(heights,row-1,col,visited,heights[row][col]);
        dfs(heights,row,col+1,visited,heights[row][col]);
        dfs(heights,row,col-1,visited,heights[row][col]);
    }

}