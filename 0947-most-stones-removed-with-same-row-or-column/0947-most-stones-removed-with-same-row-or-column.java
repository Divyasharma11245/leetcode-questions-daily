class Solution {
    static class  DisjointSet{
        ArrayList<Integer> size = new ArrayList<>();
        ArrayList<Integer> parent = new ArrayList<>();
        public DisjointSet(int n){
            for(int i = 0; i<n; i++){
                size.add(1);
                parent.add(i);
            }
        }
    
    
    public int findPar(int node){
        if(parent.get(node)==node) return node;
        int ulp = findPar(parent.get(node));
        parent.set(node, ulp);
        return parent.get(node);
    }
    
    public void unionBySize(int u, int v){
        int ulp_u = findPar(u);
        int ulp_v = findPar(v);
        if(ulp_u==ulp_v) return;
        if(size.get(ulp_u)<size.get(ulp_v)){
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_u)+size.get(ulp_v));
        }else{
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u)+size.get(ulp_v));
        }
    }
    }
    public int removeStones(int[][] stones) {
        int maxRow = 0;
        int maxCol = 0;
        int n = stones.length; 
        for(int i = 0; i<n; i++){
            maxRow = Math.max(maxRow, stones[i][0]);
            maxCol = Math.max(maxCol, stones[i][1]);
        }
        DisjointSet ds = new DisjointSet(maxRow+maxCol+2);
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i<n; i++){
            int nodeRow = stones[i][0];
            int nodeCol = stones[i][1]+maxRow+1;
            ds.unionBySize(nodeRow, nodeCol);
            set.add(nodeRow);
            set.add(nodeCol);
        }
        int cnt = 0;
        for(int node : set){
            if(ds.findPar(node)==node){
                cnt++;
            }
        }
        return n-cnt;
    }
}