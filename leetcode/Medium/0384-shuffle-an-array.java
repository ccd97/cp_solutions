// 384. Shuffle an Array
// https://leetcode.com/problems/shuffle-an-array/
// Difficulty: Medium

class Solution {

    Random random;
    int[] nums;
    int[] shuffled;

    public Solution(int[] _nums) {
        random = new Random();
        nums = _nums;
        shuffled = Arrays.copyOf(nums, nums.length);
    }

    public int[] reset() {
        return nums;
    }

    public int[] shuffle() {
        int randomIdx, tmp;
        for(int i=0; i<nums.length; i++) {
            randomIdx = random.nextInt(nums.length);
            tmp = shuffled[randomIdx];
            shuffled[randomIdx] = shuffled[i];
            shuffled[i] = tmp;
        }
        return shuffled;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */
