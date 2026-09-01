// 71. Simplify Path
// https://leetcode.com/problems/simplify-path/
// Difficulty: Medium

class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();
        for(var p : path.split("/")) {
            if(p.isEmpty() || p.equals(".")) continue;
            if(p.equals("..")) {
                if(!st.isEmpty()) st.pop();
            }
            else {
                st.push(p);
            }
        }
        String ans = "";
        while(!st.isEmpty()) {
            ans = "/" + st.pop() + ans;
        }
        return ans.isEmpty() ? "/" : ans;
    }
}
