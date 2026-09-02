// 399. Evaluate Division
// https://leetcode.com/problems/evaluate-division/
// Difficulty: Medium

class Solution {

    HashSet<String> visited = new HashSet<>();
    double value;

    public boolean dfs(HashMap<String, List<Pair<String, Double>>> gph, String curr, String target) {
        visited.add(curr);
        if(curr.equals(target)) return true;
        for(var nxt : gph.get(curr)) {
            if(!visited.contains(nxt.getKey())) {
                value = value * nxt.getValue();
                if(dfs(gph, nxt.getKey(), target)) return true;
                value = value / nxt.getValue();
            }
        }
        return false;
    }

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        int n = equations.size();
        int qn = queries.size();
        HashMap<String, List<Pair<String, Double>>> gph = new HashMap<>();
        for(int i=0; i<n; i++) {
            gph.computeIfAbsent(equations.get(i).get(0), x -> new ArrayList<>()).add(new Pair(equations.get(i).get(1), values[i]));
            gph.computeIfAbsent(equations.get(i).get(1), x -> new ArrayList<>()).add(new Pair(equations.get(i).get(0), 1.0/values[i]));
        }
        double[] ans = new double[qn];
        Arrays.fill(ans, -1);
        for(int i=0; i<qn; i++) {
            if(queries.get(i).get(0) == queries.get(i).get(1)) {
                continue;
            }
            if(!gph.containsKey(queries.get(i).get(0)) || !gph.containsKey(queries.get(i).get(1))) {
                continue;
            }
            visited.clear();
            value = 1.0;
            if(dfs(gph, queries.get(i).get(0), queries.get(i).get(1))) {
                ans[i] = value;
            }
        }
        return ans;
    }
}
