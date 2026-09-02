// 699. Falling Squares
// https://leetcode.com/problems/falling-squares/
// Difficulty: Hard

class Solution {
    public List<Integer> fallingSquares(int[][] positions) {
        List<Integer> result = new ArrayList<>();
        SortedSet<Integer> cset = new TreeSet<>();
        for(var pos : positions) {
            cset.add(pos[0]);
            cset.add(pos[0]+pos[1]);
        }
        List<Integer> ucords = new ArrayList<>(cset);
        HashMap<Integer, Integer> ccords = new HashMap<>();
        for(int i=0; i<ucords.size(); i++){
            ccords.put(ucords.get(i), i);
        }
        int maxTillNow = 0;
        int[] sim = new int[ucords.size()];
        for(var pos : positions) {
            int cx = ccords.get(pos[0]);
            int cy = ccords.get(pos[0] + pos[1]);
            int maxH = 0;
            for(int i=cx; i<cy; i++) {
                maxH = Math.max(maxH, sim[i]);
            }
            maxTillNow = Math.max(maxTillNow, maxH + pos[1]);
            for(int i=cx; i<cy; i++) {
                sim[i] = maxH + pos[1];
            }
            result.add(maxTillNow);
        }
        return result;
    }
}
