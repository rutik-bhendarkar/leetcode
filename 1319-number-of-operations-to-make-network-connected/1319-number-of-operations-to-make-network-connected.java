class disJoint{

    List<Integer> size=new ArrayList<>();
    List<Integer> parent=new ArrayList<>();

    public disJoint(int n){
        for(int i=0;i<n;i++){
            size.add(1);
            parent.add(i);
        }
    }
    public int findP(int node){
        if(node==parent.get(node)) return node;

        int ulp=findP(parent.get(node));
        parent.set(node,ulp);
        return parent.get(node);
    }
    public boolean findP(int u,int v){
        return findP(u)==findP(v);
    }
    public void unionBySize(int u,int v){
        int ulp_u=findP(u);
        int ulp_v=findP(v);

        if(ulp_u==ulp_v)return;
        if(size.get(ulp_u)>size.get(ulp_v)){
            parent.set(ulp_v,ulp_u);
            size.set(ulp_u,size.get(ulp_u)+size.get(ulp_v));
        }else{
            parent.set(ulp_u,ulp_v);
            size.set(ulp_v,size.get(ulp_v)+size.get(ulp_u));
        }
    }
    }
class Solution {
    public int makeConnected(int n, int[][] connections) {
       disJoint ds=new disJoint(n);
       int Extra=0;

       for(int i=0;i<connections.length;i++){
        int u=connections[i][0];
        int v=connections[i][1];
        if(ds.findP(u)==ds.findP(v))Extra++;
        else 
        ds.unionBySize(u,v);
       } 
       int ConCom=0;
       for(int i=0;i<n;i++){
        if(ds.parent.get(i)==i)ConCom++;
       }
       int ans=ConCom-1;
       if(ans<=Extra) return ans;
       return -1;
    }
}