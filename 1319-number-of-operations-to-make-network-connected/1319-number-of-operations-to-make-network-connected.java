class Solution {
    class  DisjointSet{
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
    public int makeConnected(int n, int[][] connections) {
        DisjointSet ds = new DisjointSet(n);
        int extra = 0;
        int comp = 0;
        for(int i = 0; i<connections.length; i++){
            int u = connections[i][0];
            int v = connections[i][1];
            if(ds.findPar(u)==ds.findPar(v)){
                extra++;
            }else{
                ds.unionBySize(u, v);
            }
        }
        for(int i = 0; i<ds.parent.size(); i++){
            if(ds.parent.get(i)==i){
                comp++;
            }
        }
        if(comp-1<=extra){
            return comp-1;
        }
        return -1;
    }
}