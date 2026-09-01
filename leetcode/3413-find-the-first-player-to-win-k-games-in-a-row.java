// 3413. Find The First Player to win K Games in a Row
// https://leetcode.com/problems/find-the-first-player-to-win-k-games-in-a-row/
// Difficulty: Medium

class Solution {
    public int findWinningPlayer(int[] skills, int k) {
        List<int[]> lst = new LinkedList<>();
        for(int i=0; i<skills.length; i++) {
            lst.add(new int[]{skills[i], i});
        }
        int maxWins = 0, wins = 0, finalWinner = -1, currWinner = -1;
        for(int i=0; i<skills.length; i++) {
            int winner = -1, loser = -1;
            if(lst.get(0)[0]<lst.get(1)[0]) {
                winner = 1;
                loser = 0;
            }
            else {
                winner = 0;
                loser = 1;
            }
            if(currWinner == lst.get(winner)[1]) {
                wins++;
            }
            else {
                currWinner = lst.get(winner)[1];
                wins = 1;
            }
            if(wins > maxWins) {
                maxWins = wins;
                finalWinner = currWinner;
            }
            if(maxWins >= k) {
                return finalWinner;
            }
            lst.add(lst.get(loser));
            lst.remove(loser);
        }
        return lst.get(0)[1];
    }
}
