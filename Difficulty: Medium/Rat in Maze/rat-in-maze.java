class Solution {
    public void generate(int row,int col,StringBuilder sb,int[][] visited,ArrayList<String> ans,int[][] arr,int n){
        if(row==n-1&&col==n-1){
            ans.add(sb.toString());
            return;
        }
        if(row<n-1&&visited[row+1][col]==0&&arr[row+1][col]==1){
            visited[row+1][col]=1;
            sb.append('D');
            generate(row+1,col,sb,visited,ans,arr,n);
            visited[row+1][col]=0;
            sb.deleteCharAt(sb.length()-1);
        }
        if(col>0&&visited[row][col-1]==0&&arr[row][col-1]==1){
            visited[row][col-1]=1;
            sb.append('L');
            generate(row,col-1,sb,visited,ans,arr,n);
            visited[row][col-1]=0;
            sb.deleteCharAt(sb.length()-1);
        }
        if(col<n-1&&visited[row][col+1]==0&&arr[row][col+1]==1){
            visited[row][col+1]=1;
            sb.append('R');
            generate(row,col+1,sb,visited,ans,arr,n);
            visited[row][col+1]=0;
            sb.deleteCharAt(sb.length()-1);
        }
        if(row>0&&visited[row-1][col]==0&&arr[row-1][col]==1){
            visited[row-1][col]=1;
            sb.append('U');
            generate(row-1,col,sb,visited,ans,arr,n);
            visited[row-1][col]=0;
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        int n=maze.length;
        ArrayList<String> ans=new ArrayList<>();
        if(n == 0 || maze[0][0] == 0 || maze[n-1][n-1] == 0)
            return ans;
        int[][] visited=new int[n][n];
        visited[0][0]=1;
        StringBuilder sb=new StringBuilder();
        generate(0,0,sb,visited,ans,maze,n);
        return ans;
    }
}