class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        // email, groupIdx
        Map<String, Integer> emailToGroup = new HashMap<>();

        UnionFind uf = new UnionFind(accounts.size());

        for(int groupIdx = 0; groupIdx < accounts.size(); groupIdx++){
            for(int i = 1; i < accounts.get(groupIdx).size(); i++){
                String email = accounts.get(groupIdx).get(i);

                if(emailToGroup.containsKey(email)){
                    int u = emailToGroup.get(email);
                    uf.union(u, groupIdx);
                }else{
                    emailToGroup.put(email, groupIdx);
                }
            }
        }

        // groupIdx, [emails]
        Map<Integer, List<String>> emailGroup = new HashMap<>();

        for(Map.Entry<String, Integer> e: emailToGroup.entrySet()){
            String email = e.getKey();
            int groupIdx = e.getValue();
            
            int idx = uf.find(groupIdx);

            emailGroup.putIfAbsent(idx, new ArrayList<>());
            emailGroup.get(idx).add(email);
        }

        List<List<String>> res = new ArrayList<>();
        for(Map.Entry<Integer, List<String>> e: emailGroup.entrySet()){
            List<String> group = new ArrayList<>();
            int idx = e.getKey();
            String name = accounts.get(idx).get(0);
            group.add(name);
            Collections.sort(e.getValue());
            group.addAll(e.getValue());

            res.add(group);
        }
        return res;
    }
}

class UnionFind{
    int n;
    int[] parent;
    UnionFind(int n){
        this.n = n;
        parent = new int[n];
        Arrays.fill(parent, -1);
    }

    public void union(int u, int v){
        int pu = find(u);
        int pv = find(v);

        if(pu == pv) return;

        if(parent[pu] <= parent[pv]){
            parent[pu] += parent[pv];
            parent[pv] = pu;
        }else{
            parent[pv] += parent[pu];
            parent[pu] = pv;
        }
    }

    public int find(int u){
        if(parent[u] < 0) return u;

        parent[u] = find(parent[u]);

        return parent[u];
    }
}