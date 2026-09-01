// 721. Accounts Merge
// https://leetcode.com/problems/accounts-merge/
// Difficulty: Medium

class Solution {

    class UnionFind {
        int[] parent;

        UnionFind(int sz) {
            parent = new int[sz];
            for(int i=0; i<sz; i++) parent[i] = i;
        }

        void union(int i, int j) {
            parent[find(i)] = find(j);
        }

        int find(int i) {
            if(parent[i] == i) return i;
            else return find(parent[i]);
        }

        HashMap<Integer, List<Integer>> getAllGroups() {
            HashMap<Integer, List<Integer>> mp = new HashMap<>();
            for(int i=0; i<parent.length; i++) {
                var p = find(parent[i]);
                if(mp.containsKey(p))
                    mp.get(p).add(i);
                else
                    mp.put(p, new ArrayList<>(List.of(i)));
            }
            return mp;
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        UnionFind uf = new UnionFind(accounts.size());
        for(int i=0; i<accounts.size(); i++) {
            var cl = accounts.get(i);
            HashSet<String> st = new HashSet<>(cl.subList(1,cl.size()));
            for(int j=i+1; j<accounts.size(); j++) {
                for(int k=1; k<accounts.get(j).size(); k++) {
                    if(st.contains(accounts.get(j).get(k))) {
                        uf.union(i, j);
                        break;
                    }
                }
            }
        }
        List<List<String>> merged = new ArrayList<>();
        for(var es : uf.getAllGroups().values()) {
            String person = null;
            SortedSet<String> st = new TreeSet<>();
            for(var idx : es) {
                var cl = accounts.get(idx);
                person = cl.get(0);
                st.addAll(cl.subList(1, cl.size()));
            }
            List<String> fl = new ArrayList<>(List.of(person));
            fl.addAll(st);
            merged.add(fl);
        }
        return merged;
    }
}
