// 3864. Count the Number of Computer Unlocking Permutations
// https://leetcode.com/problems/count-the-number-of-computer-unlocking-permutations/
// Difficulty: Medium

class Solution {
    public int countPermutations(int[] complexity) {
        for(int i=1; i<complexity.length; i++) {
            if(complexity[i] <= complexity[0]) return 0;
        }
        long result = 1;
        for(int i=1; i<complexity.length; i++) {
            result = (result * i) % 1000000007;
        }
        return (int) result;
    }
}
