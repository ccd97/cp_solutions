// 149. Max Points on a Line
// https://leetcode.com/problems/max-points-on-a-line/
// Difficulty: Hard

class Solution {

    class UnionFind {

        int[] parent;

        UnionFind(int sz) {
            parent = new int[sz];
            for(int i=0; i<sz; i++)
                parent[i] = i;
        }

        int find(int x) {
            if(parent[x] == x) return x;
            else return find(parent[x]);
        }

        void union(int x, int y){
            int p1 = find(x);
            int p2 = find(y);
            parent[p2] = p1;
        }

        int largestSet() {
            int ans = 0;
            HashMap<Integer, Integer> mp = new HashMap<>();
            for(int i=0; i<parent.length; i++) {
                mp.merge(parent[i], 1, Integer::sum);
            }
            for(var e : mp.values()) {
                ans = Math.max(ans, e);
            }
            return ans;
        }
    }

    public boolean isColinear(int[] p1, int[] p2, int[] p3) {
        return (p1[0]*(p2[1]-p3[1]) + p2[0]*(p3[1]-p1[1]) + p3[0]*(p1[1]-p2[1])) == 0;
    }

    public int maxPoints(int[][] points) {
        int n = points.length;
        if(n == 1 || n == 2) return n;
        var uf = new UnionFind(302*302);
        for(int i=0; i<n; i++) {
            for(int j=i+1; j<n; j++) {
                for(int k=j+1; k<n; k++) {
                    if(isColinear(points[i],points[j],points[k])) uf.union(i*301+j, i*301+k);
                }
            }
        }
        int lcs = uf.largestSet();
        return lcs+1;
    }
}
