// 22. Generate Parentheses
// https://leetcode.com/problems/generate-parentheses/
// Difficulty: Medium

class Solution {

    int n;
    List<String> ans = new ArrayList<>();

    public void solve(int lb, int rb, String curr) {
        if(rb-lb > 1) return;
        if(lb == rb && (lb + rb) == 2*n) ans.add(curr + ")");
        else {
            if(lb < n) solve(lb+1, rb, curr+"(");
            if(rb < n) solve(lb, rb+1, curr+")");
        }
    }


    public List<String> generateParenthesis(int _n) {
        n = _n;
        solve(1,1,"(");
        return ans;
    }
}
