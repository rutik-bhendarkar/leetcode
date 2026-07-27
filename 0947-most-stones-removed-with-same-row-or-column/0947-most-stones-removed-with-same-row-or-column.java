class DisjointSet {
    List<Integer> rank = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();
    public DisjointSet(int n) {
        for (int i = 0; i <= n; i++) {
            rank.add(0);
            parent.add(i);
            size.add(1);
        }
    }

    public int findUPar(int node) {
        if (node == parent.get(node)) {
            return node;
        }
        int ulp = findUPar(parent.get(node));
        parent.set(node, ulp);
        return parent.get(node);
    }

    public void unionByRank(int u, int v) {
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);
        if (ulp_u == ulp_v) return;
        if (rank.get(ulp_u) < rank.get(ulp_v)) {
            parent.set(ulp_u, ulp_v);
        } else if (rank.get(ulp_v) < rank.get(ulp_u)) {
            parent.set(ulp_v, ulp_u);
        } else {
            parent.set(ulp_v, ulp_u);
            int rankU = rank.get(ulp_u);
            rank.set(ulp_u, rankU + 1);
        }
    }

    public void unionBySize(int u, int v) {
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);
        if (ulp_u == ulp_v) return;
        if (size.get(ulp_u) < size.get(ulp_v)) {
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_v) + size.get(ulp_u));
        } else {
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
        }
    }
}
class Solution {
    public int removeStones(int[][] stones) {
        int mrow=0,mcol=0;
        int n=stones.length;
        for(int i=0;i<n;i++){
            mrow=Math.max(mrow,stones[i][0]);
            mcol=Math.max(mcol,stones[i][1]);
        }
       DisjointSet ds=new DisjointSet(mcol+mrow+1);
       HashMap<Integer,Integer>sNode=new HashMap<>();
       for(int i=0;i<n;i++){
        int nrow=stones[i][0];
        int ncol=stones[i][1]+mrow+1;
        ds.unionBySize(nrow,ncol);
        sNode.put(nrow,1);
        sNode.put(ncol,1);
       }
       int cnt=0;
       for(Map.Entry<Integer,Integer>it:sNode.entrySet()){
        if(ds.findUPar(it.getKey())==it.getKey()){
            cnt++;
        }
       } 
       return n-cnt;
    }

}