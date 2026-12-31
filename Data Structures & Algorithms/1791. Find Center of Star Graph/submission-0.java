class Solution {
    public int findCenter(int[][] edges) {
        int v = edges[0][0];
        int u =edges[0][1];
        
        if(v == edges[1][1] || v == edges[1][0]){
            return v;
        }
        return u;
    }
}
