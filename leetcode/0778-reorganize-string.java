// 778. Reorganize String
// https://leetcode.com/problems/reorganize-string/
// Difficulty: Medium

class Solution {
    public String reorganizeString(String input) {
        int[] count = new int[26];
        for(int i=0; i<input.length(); i++) {
            count[input.charAt(i)-'a']++;
        }

        PriorityQueue<int[]> queue = new PriorityQueue<>((a,b) -> b[1] - a[1]);
        for(int i=0; i<26; i++) {
            if(count[i] != 0) queue.add(new int[]{i, count[i]});
        }

        boolean success = true;
        String result = "#";

        while(queue.size() > 1) {
            var ele1 = queue.poll();
            var ele2 = queue.poll();
            char ch1 = (char)('a' + ele1[0]);
            char ch2 = (char)('a' + ele2[0]);

            if(result.charAt(result.length()-1) == ch1) result += ch2 + "" + ch1;
            else result += ch1 + "" + ch2;

            if(ele1[1] > 1) queue.add(new int[]{ele1[0], ele1[1]-1});
            if(ele2[1] > 1) queue.add(new int[]{ele2[0], ele2[1]-1});
        }

        if(queue.size() == 1 && queue.peek()[1] == 1 && (char)('a' + queue.peek()[0]) != result.charAt(result.length()-1)) {
            result += (char)('a' + queue.poll()[0]);
        }

        if(!queue.isEmpty()) {
            success = false;
        }

        return success ? result.substring(1) : "";
    }
}
