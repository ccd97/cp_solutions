// 1407. Group the People Given the Group Size They Belong To
// https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/
// Difficulty: Medium

class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        List<int[]> sortedGrpSz = new ArrayList<>();
        for(int i=0; i<groupSizes.length; i++)
            sortedGrpSz.add(new int[]{groupSizes[i], i});
        Collections.sort(sortedGrpSz, (a,b) -> a[0]-b[0]);

        List<List<Integer>> ans = new ArrayList<>();
        int idx = 0;
        while(idx < groupSizes.length) {
            int currSz = sortedGrpSz.get(idx)[0];
            List<Integer> grp = new ArrayList<>();
            for(int i=0; i<currSz; i++) {
                grp.add(sortedGrpSz.get(idx)[1]);
                idx++;
            }
            ans.add(grp);
        }

        return ans;
    }
}
