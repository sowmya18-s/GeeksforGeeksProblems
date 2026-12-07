class Solution {
    public boolean possible(int node,int color,ArrayList<ArrayList<Integer>>adj,int m,int[] colored){
        for(int i=0;i<adj.get(node).size();i++){
            if(colored[adj.get(node).get(i)]==color){
                return false;
            }
        }
        return true;
    }
    public boolean generate(int node,int[] colored,ArrayList<ArrayList<Integer>> adj,int m){
        if(node==adj.size()){
            return true;
        }
        for(int color=1;color<=m;color++){
            if(possible(node,color,adj,m,colored)){
                colored[node]=color;
                if(generate(node+1,colored,adj,m)){
                    return true;
                }
                colored[node]=0;
            }
        }
        return false;
    }
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        // code here
        int[] colored=new int[adj.size()];
        boolean ans=generate(0,colored,adj,m);
        return ans;
    }
}