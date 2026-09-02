// 636. Exclusive Time of Functions
// https://leetcode.com/problems/exclusive-time-of-functions/
// Difficulty: Medium

class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] res = new int[n];
        ArrayDeque<int[]> stack = new ArrayDeque<>();
        int ct = 0;
        for(String l : logs) {
            var ss = l.split(":");
            int id = Integer.parseInt(ss[0]);
            int type = (ss[1].equals("start")) ? 0 : 1;
            int ts = Integer.parseInt(ss[2]);

            if(stack.isEmpty()) {
                stack.push(new int[] {id, type, ts});
            }
            else {
                var top = stack.peek();
                if(top[0] == id && top[1] != type) {
                    res[top[0]] += ts - ct + 1;
                    stack.pop();
                }
                else {
                    res[top[0]] += ts - ct - 1;
                    stack.push(new int[] {id, type, ts});
                }
            }
            ct = ts;
        }
        return res;
    }
}
