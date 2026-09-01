// 903. Implement Rand10() Using Rand7()
// https://leetcode.com/problems/implement-rand10-using-rand7/
// Difficulty: Medium

/**
 * The rand7() API is already defined in the parent class SolBase.
 * public int rand7();
 * @return a random integer in the range 1 to 7
 */
class Solution extends SolBase {
    public int rand10() {
        int rNum = 7*(rand7()-1) + rand7()-1;
        if(rNum >= 40) return rand10();
        else return rNum%10 + 1;
    }
}
