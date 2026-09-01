// 691. Stickers to Spell Word
// https://leetcode.com/problems/stickers-to-spell-word/
// Difficulty: Hard

/*
 * @lc app=leetcode id=691 lang=java
 *
 * [691] Stickers to Spell Word
 *
 * https://leetcode.com/problems/stickers-to-spell-word/description/
 *
 * algorithms
 * Hard (50.61%)
 * Likes:    1340
 * Dislikes: 130
 * Total Accepted:    97.4K
 * Total Submissions: 191.3K
 * Testcase Example:  '["with","example","science"]\n"thehat"'
 *
 * We are given n different types of stickers. Each sticker has a lowercase
 * English word on it.
 *
 * You would like to spell out the given string target by cutting individual
 * letters from your collection of stickers and rearranging them. You can use
 * each sticker more than once if you want, and you have infinite quantities of
 * each sticker.
 *
 * Return the minimum number of stickers that you need to spell out target. If
 * the task is impossible, return -1.
 *
 * Note: In all test cases, all words were chosen randomly from the 1000 most
 * common US English words, and target was chosen as a concatenation of two
 * random words.
 *
 *
 * Example 1:
 *
 *
 * Input: stickers = ["with","example","science"], target = "thehat"
 * Output: 3
 * Explanation:
 * We can use 2 "with" stickers, and 1 "example" sticker.
 * After cutting and rearrange the letters of those stickers, we can form the
 * target "thehat".
 * Also, this is the minimum number of stickers necessary to form the target
 * string.
 *
 *
 * Example 2:
 *
 *
 * Input: stickers = ["notice","possible"], target = "basicbasic"
 * Output: -1
 * Explanation:
 * We cannot form the target "basicbasic" from cutting letters from the given
 * stickers.
 *
 *
 *
 * Constraints:
 *
 *
 * n == stickers.length
 * 1 <= n <= 50
 * 1 <= stickers[i].length <= 10
 * 1 <= target.length <= 15
 * stickers[i] and target consist of lowercase English letters.
 *
 *
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

class Solution {

    boolean isSet(int state, int idx) {
        return (state & (1<<idx)) != 0;
    }

    int reset(int state, int idx) {
        return state & ~(1 << idx);
    }

    int dp[][] = new int[50][1<<16];


    public int solve(String[] stickers, String target, int idx, int state) {
        if(state == 0) return 0;
        if(idx >= stickers.length) return 51;

        if(dp[idx][state] != -1) return dp[idx][state];

        int newState = state;
        for(int i=0; i<stickers[idx].length(); i++) {
            for(int j=0; j<target.length(); j++) {
                if(stickers[idx].charAt(i) == target.charAt(j) && isSet(newState, j)) {
                    newState = reset(newState, j);
                    break;
                }
            }
        }

        // op1
        int op1 = 51, op2 = 51;
        if(newState != state) {
            op1 = 1 + solve(stickers, target, idx+1, newState);
            op2 = 1 + solve(stickers, target, idx, newState);
        }

        // op2
        int op3 = solve(stickers, target, idx+1, state);

        int result = Math.min(op1, Math.min(op2, op3));

        dp[idx][state] = result;
        return result;
    }

    public int minStickers(String[] stickers, String target) {
        for(int i=0; i<50; i++) Arrays.fill(dp[i], -1);
        int result = solve(stickers, target, 0, (1<<(target.length()))-1);
        return result == 51 ? -1 : result;
    }
}
// @lc code=end
