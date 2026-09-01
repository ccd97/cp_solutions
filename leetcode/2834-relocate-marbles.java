// 2834. Relocate Marbles
// https://leetcode.com/problems/relocate-marbles/
// Difficulty: Medium

class Solution {
    public List<Integer> relocateMarbles(int[] nums, int[] moveFrom, int[] moveTo) {
        Set<Integer> set = new HashSet<Integer>();
        for(var n : nums) set.add(n);
        for(int i=0; i<moveFrom.length; i++) {
            set.remove(moveFrom[i]);
            set.add(moveTo[i]);
        }
        var lst = new ArrayList<>(set);
        Collections.sort(lst);
        return lst;
    }
}
