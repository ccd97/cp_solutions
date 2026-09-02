// 2149. Remove Colored Pieces if Both Neighbors are the Same Color
// https://leetcode.com/problems/remove-colored-pieces-if-both-neighbors-are-the-same-color/
// Difficulty: Medium

class Solution {
    public boolean winnerOfGame(String colors) {
        int count = 0, at = 0, bt = 0;
        boolean a = true;
        for(var ch : colors.toCharArray()) {
            if((ch == 'A' && a) || (ch == 'B' && !a)) count++;
            else {
                if(a) at += Math.max(0, count-2);
                else bt += Math.max(0, count-2);
                count = 1;
                a = !a;
            }
        }
        if(a) at += Math.max(0, count-2);
        else bt += Math.max(0, count-2);
        return at > bt;
    }
}
