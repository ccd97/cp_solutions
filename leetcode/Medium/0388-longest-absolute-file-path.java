// 388. Longest Absolute File Path
// https://leetcode.com/problems/longest-absolute-file-path/
// Difficulty: Medium

import java.util.ArrayDeque;

class Solution {

    record Tuple(int x, int y) {}

    public int lengthLongestPath(String input) {
        input = input.replace("\t", "~\t");
        String[] sinput = input.split("\n|\t");

        if(sinput.length == 1 && sinput[0].contains("."))
            return sinput[0].length();

        int idx = 1, maxLen = 0;
        ArrayDeque<Tuple> stack = new ArrayDeque<>();
        stack.push(new Tuple(0, 0));
        while(idx < sinput.length) {
            int tc = 0, pidx = idx-1;
            while("~".equals(sinput[idx])) {
                tc++;
                idx++;
            }
            if(idx >= sinput.length) return 0;
            while(stack.peek().x > tc) stack.pop();
            if(stack.peek().x == tc) stack.push(new Tuple(tc, stack.peek().y));
            else if(stack.peek().x < tc) stack.push(new Tuple(tc, stack.peek().y + sinput[pidx].length()));
            if(sinput[idx].contains(".")) maxLen = Math.max(maxLen, stack.peek().x + stack.peek().y + sinput[idx].length());
            idx++;
        }

        return maxLen;
    }
}
