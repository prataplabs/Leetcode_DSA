class Solution {
    public int findCenter(int[][] edges) {
        int cen1 = edges[0][0];
        int cen2 = edges[0][1];

        if( edges[1][0] == cen1 ||  edges[1][1] == cen1){
            return cen1;
        }else if(edges[1][0] == cen2 ||  edges[1][1] == cen2){
            return cen2;
        }

        return 0;
        
    }
}