// 951. Partition Array into Disjoint Intervals
// https://leetcode.com/problems/partition-array-into-disjoint-intervals/
// Difficulty: Medium

class Solution {
    public int partitionDisjoint(int[] nums) {
        int p1 = 0, p2 = 1;
        while(p2 < nums.length) {
            if(nums[p2] < nums[p1]) {
                p2++;
            }
            else {
                boolean suc = true;
                for(int i=p2+1; i<nums.length; i++) {
                    if(nums[i] < nums[p1]) {
                        suc = false;
                        break;
                    }
                }
                if(suc) return p2;
                else {
                    p1 = p2;
                    p2++;
                }
            }
        }
        return p1+1;
    }
}
