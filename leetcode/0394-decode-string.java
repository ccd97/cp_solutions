// 394. Decode String
// https://leetcode.com/problems/decode-string/
// Difficulty: Medium

class Solution {
    public String decodeString(String s) {
        Stack<Object> stack = new Stack<>();
        int num = 0;
        String currStr = "";

        for (char c : s.toCharArray()) {
            if (c <= '9' && c >= '0') {
                num = num * 10 + (c - '0');
            }
            else if (c == '[') {
                stack.push(num);
                stack.push(currStr);
                num = 0;
                currStr = "";
            }
            else if (c == ']') {
                String prevStr = (String) stack.pop();
                int repeat = (int) stack.pop();
                for (int i = 0; i < repeat; i++) {
                    prevStr += currStr;
                }
                currStr = prevStr;
            }
            else {
                currStr += c;
            }
        }
        return currStr;
    }
}
