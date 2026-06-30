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
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
     int  n=accounts.size();
     disJoint ds=new disJoint(n);
     HashMap<String,Integer> mailNode=new HashMap<>();

     for(int i=0;i<n;i++){
        for(int j=1;j<accounts.get(i).size();j++){

            String mail=accounts.get(i).get(j);
            if(mailNode.containsKey(mail)==false){
                mailNode.put(mail,i);
            }else{
                ds.unionBySize(i,mailNode.get(mail));
            }

        }
     }

     ArrayList<String>[]mergeNode=new ArrayList[n];

     for(int i=0;i<n;i++){
        mergeNode[i]=new ArrayList<>();
     }

     for(Map.Entry<String,Integer>it:mailNode.entrySet()){
        String mail=it.getKey();
        int node=ds.findP(it.getValue());
        mergeNode[node].add(mail);
     }
     List<List<String>> ans=new ArrayList<>();

     for(int i=0;i<n;i++){
        if(mergeNode[i].size()==0)continue;
        Collections.sort(mergeNode[i]);
        List<String> temp=new ArrayList<>();
        temp.add(accounts.get(i).get(0));
        for(String it:mergeNode[i]){
            temp.add(it);
        }
        ans.add(temp);
     }
     return ans;
    }
}