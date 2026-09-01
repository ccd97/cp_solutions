// 1648. Minimum Insertions to Balance a Parentheses String
// https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/
// Difficulty: Medium

class Solution {
    public int minInsertions(String s) {
        int ans = 0;
        Stack<Character> stack = new Stack();
        String semis = "";
        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i) == '(') semis += '(';
            else if(s.charAt(i) == ')' && (i+1) != s.length() && s.charAt(i+1) == ')') {
                semis += ")";
                i++;
            }
            else {
                semis += ")";
                ans++;
            }
        }
        for(int i=0; i<semis.length(); i++) {
            if(!stack.isEmpty() && stack.peek() == '(' && semis.charAt(i) == ')')
                stack.pop();
            else stack.push(semis.charAt(i));
        }
        while(!stack.isEmpty()) {
            if(stack.peek() == '(') {
                ans+=2;
                stack.pop();
            }
            else {
                ans+=1;
                stack.pop();
            }
        }
        return ans;
    }
}
